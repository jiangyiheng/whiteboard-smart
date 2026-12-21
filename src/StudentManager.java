import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class StudentManager {

    public static final String DEFAULT_CSV_FILE = "students.csv";
    private static final String CSV_HEADER =
            "studentID,lastName,middleName,firstName,admission,programme,credits,completedCredits,isActive";

    private final List<Student> students = new ArrayList<>();
    private final Set<String> studentIds = new HashSet<>();

    public StudentManager() {
    }

    /**
     * Adds a new student record after validating uniqueness of studentID.
     */
    public boolean add(Student aStudent) throws StudentManagementException {
        if (aStudent == null) {
            throw new StudentManagementException("Student record cannot be null.");
        }
        String id = aStudent.getStudentID();
        if (id == null || id.trim().isEmpty()) {
            throw new StudentManagementException("Student ID cannot be blank.");
        }
        if (this.studentIds.contains(id)) {
            throw new StudentManagementException("Duplicate Student ID: " + id + " already exists.");
        }
        this.students.add(aStudent);
        this.studentIds.add(id);
        return true;
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(this.students);
    }

    public boolean getExistenceByID(String aID) {
        return aID != null && this.studentIds.contains(aID.trim());
    }

    public Student getStudentByID(String aID) throws StudentManagementException {
        if (aID == null || aID.trim().isEmpty()) {
            throw new StudentManagementException("Student ID cannot be blank.");
        }
        String target = aID.trim();
        for (Student stu : this.students) {
            if (target.equals(stu.getStudentID())) {
                return stu;
            }
        }
        throw new StudentManagementException("Student ID not found: " + target);
    }

    public boolean deleteStudentByID(String aID) throws StudentManagementException {
        Student target = this.getStudentByID(aID);
        this.students.remove(target);
        this.studentIds.remove(target.getStudentID());
        return true;
    }

    public double calculateTuition(String aID) throws StudentManagementException {
        Student target = this.getStudentByID(aID);
        return target.calculateTuition();
    }

    /**
     * Saves all current student records to a UTF-8 CSV file.
     */
    public int saveToFile(String aFilePath) throws IOException {
        Path path = Paths.get(aFilePath);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (Student stu : this.students) {
                String line = String.join(",",
                        escapeCsv(stu.getStudentID()),
                        escapeCsv(stu.getLastName()),
                        escapeCsv(stu.getMiddleName()),
                        escapeCsv(stu.getFirstName()),
                        escapeCsv(stu.getAdmission()),
                        escapeCsv(stu.getProgramme()),
                        String.valueOf(stu.getCredits()),
                        String.valueOf(stu.getCompletedCredits()),
                        String.valueOf(stu.getActiveStatus()));
                writer.write(line);
                writer.newLine();
            }
        }
        return this.students.size();
    }

    /**
     * Loads student records from a UTF-8 CSV file, skipping duplicate IDs.
     */
    public int loadFromFile(String aFilePath) throws IOException, StudentManagementException {
        Path path = Paths.get(aFilePath);
        if (!Files.exists(path)) {
            throw new StudentManagementException("File not found: " + aFilePath);
        }
        int loadedCount = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine(); // skip header if present
            if (line == null) {
                return 0;
            }
            if (!line.trim().startsWith("studentID,")) {
                if (this.addFromCsvLine(line)) {
                    loadedCount++;
                }
            }
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                if (this.addFromCsvLine(line)) {
                    loadedCount++;
                }
            }
        }
        return loadedCount;
    }

    private boolean addFromCsvLine(String aLine) throws StudentManagementException {
        String[] fields = parseCsvLine(aLine);
        if (fields.length < 9) {
            throw new StudentManagementException("Malformed CSV line (expected 9 columns): " + aLine);
        }
        String id = fields[0].trim();
        if (this.getExistenceByID(id)) {
            return false; // Skip duplicates cleanly when loading
        }
        try {
            double credits = Double.parseDouble(fields[6].trim());
            double completedCredits = Double.parseDouble(fields[7].trim());
            boolean isActive = Boolean.parseBoolean(fields[8].trim());
            Student stu = new Student(
                    fields[1], fields[2], fields[3],
                    id, fields[4], fields[5],
                    credits, completedCredits, isActive);
            return this.add(stu);
        } catch (NumberFormatException e) {
            throw new StudentManagementException("Invalid numeric value in CSV line: " + aLine);
        }
    }

    private static String escapeCsv(String aValue) {
        String val = aValue == null ? "" : aValue;
        if (val.contains(",") || val.contains("\"") || val.contains("\n")) {
            return "\"" + val.replace("\"", "\"\"") + "\"";
        }
        return val;
    }

    private static String[] parseCsvLine(String aLine) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < aLine.length(); i++) {
            char ch = aLine.charAt(i);
            if (inQuotes) {
                if (ch == '"') {
                    if (i + 1 < aLine.length() && aLine.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(ch);
                }
            } else {
                if (ch == '"') {
                    inQuotes = true;
                } else if (ch == ',') {
                    fields.add(current.toString());
                    current.setLength(0);
                } else {
                    current.append(ch);
                }
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }

    /**
     * Loads fictional sample records via reflection so SampleData.java remains completely optional.
     * Returns -1 if SampleData module is not present on the classpath.
     */
    public int loadSampleData() {
        try {
            Class<?> sampleClass = Class.forName("SampleData");
            Method getStudents = sampleClass.getMethod("getStudents");
            Student[] samples = (Student[]) getStudents.invoke(null);
            int added = 0;
            for (Student s : samples) {
                if (!this.getExistenceByID(s.getStudentID())) {
                    try {
                        if (this.add(s)) {
                            added++;
                        }
                    } catch (StudentManagementException ignored) {
                        // Already checked existence above
                    }
                }
            }
            return added;
        } catch (ClassNotFoundException e) {
            return -1;
        } catch (ReflectiveOperationException e) {
            return -1;
        }
    }
}
