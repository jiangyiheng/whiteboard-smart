import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SMART{

    private final StudentManager manager = new StudentManager();
    private final Scanner scanner = new Scanner(new InputStreamReader(System.in, StandardCharsets.UTF_8));
    private boolean isRunning = true;

    private final String[] welcomeStrings = {
        "********************************************",
        "*                                          *",
        "*                  SMaRT                   *",
        "*  Student Management and Record Tracker   *",
        "*         Version 1.0  (C) 2026            *",
        "*                                          *",
        "********************************************",
    };
    
    private final String[] goodbyeStrings = {
        "                                            ",
        "***      SESSION TERMINATED BY USER      ***",
        "                                            "
    };

    private final String[] menuStrings = {
        // Only essential commands are presented to user.
        "************ Available commands ************",
        "ADD            Add a student record",
        "CALCULATE      Calculate a student's tuition",
        "DELETE         Delete a student record",
        "EDIT           Edit a student record",
        "FIND           Find a student record",
        "LIST           List all student records",
        "LOAD           Load records from CSV file",
        "SAVE           Save records to CSV file",
        "SEED           Load sample student dataset",
        //"CLS            Clear the screen",
        //"VER            Display version information",
        "HELP / ?       Display this menu",
        "EXIT           Exit this program",
        "********************************************",
        "For more information, please refer to README.md"
    };
    //private final String promptString = "Please enter a command: ";
    private final String promptString = "SMaRT> ";

    public SMART(){ }

    private void newLine(int aNum){
        for (int i=0; i < aNum; i++){
            System.out.println();
        }
    }
    
    private void display(List<String> aArrayStrings){
        for (String string : aArrayStrings){
            System.out.println(string);
        }
    }
    
    private void display(String[] aStringArray){
        for (String string : aStringArray){
            System.out.println(string);
        }
    }

    private void display(String aString){
        System.out.println(aString);
    }

    private void displayInline(String[] aStringArray){
        for (String string : aStringArray){
            System.out.print(string);
        }
    }

    private void displayInline(String aString){
        System.out.print(aString);
    }

    private String prompt(){
        String userInput;
        this.displayInline(promptString);
        userInput = this.scanner.nextLine().trim().toUpperCase();
        return userInput;
    }

    public void start() {
        this.display(welcomeStrings);
        this.newLine(1);
        this.display(menuStrings);
        this.newLine(1);
        
        while (isRunning) {
            try {
                this.exec(this.prompt());
            } catch (Exception e) {
                this.display("[ERROR] " + e.getMessage());
            }
        }
    }

    private void exec(String aCommand) throws StudentManagementException {
        boolean useNewline = true;
        LocalDateTime now = LocalDateTime.now();
        switch (aCommand) {
            // business related commands
            case "" -> useNewline = false;
            case "ADD","CREATE"             -> this.add();
            case "CALCULATE","CALC"         -> this.calculate();
            case "DELETE","DEL","REMOVE"    -> this.delete();
            case "EDIT","MODIFY","UPDATE"   -> this.edit();
            case "FIND","SEARCH","WHOIS"    -> this.find();
            case "LIST","LS"                -> this.list();
            case "LOAD"                     -> this.load();
            case "SAVE"                     -> this.save();
            case "SEED","SAMPLE"            -> this.seed();

            // other commands
            case "DATE","DAY"   -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            case "DATETIME"     -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            case "TIME","NOW"   -> this.display(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            case "HELP","?"     -> this.display(this.menuStrings);
            case "TEST","HI"    -> this.display("[OK] SYSTEM RESPONSIVE.");
            case "VERSION","VER"-> this.display("SMaRT Version 1.0 (C) 2026");
            case "EXIT","QUIT","SHUTDOWN","BYE","GOODBYE","HALT" -> {
                this.display(goodbyeStrings);
                this.isRunning = false;
            }
            case "WHOAMI"       -> this.display("You are SMaRT host");
            default -> {this.display("[ERROR] UNKNOWN COMMAND: " + aCommand + ".");
                        this.display("Type HELP or ? for command list.");}
        }
        if (useNewline) {
            this.newLine(1);
        }
    }
    
    private boolean add(){
        
        this.display("Supply name and enrollment information: ");
        
        boolean isNameConfirmed = false;
        boolean isEnrollmentConfirmed = false;
        
        String lastName = "";
        String middleName = "";
        String firstName = "";
        
        String studentID = "";
        int admissionType = -1;
        int programmeType = -1;
        
        String previewName;
        String previewEnrollment;
        
        while (!isNameConfirmed) {
            
            String tempFirstName = "";
            String tempMiddleName;
            String tempLastName;
            
            boolean isFirstNameAttempted = false;
            
            this.newLine(1);

            this.displayInline("Last name   : ");
            tempLastName = scanner.nextLine().trim().toUpperCase();  
            this.displayInline("Middle name : ");
            tempMiddleName = scanner.nextLine().trim();

            // This project assumes that a firstname is mandatory for everyone.
            while (tempFirstName.isEmpty()) {
                if (isFirstNameAttempted) {this.display("[WARNING] A first name is mandatory.");}
                this.displayInline("First name  : ");
                tempFirstName = scanner.nextLine().trim();
                isFirstNameAttempted = true;
            }
            
            // preview fullname
            previewName = (!tempLastName.isEmpty() ? (tempLastName + ", ") : "")
                        + tempFirstName
                        + (!tempMiddleName.isEmpty() ? (" " + tempMiddleName) : "");

            this.newLine(1);
            this.display("Fullname    : " + previewName);  
            this.newLine(1);

            if (this.promptYesNo("Is name confirmed? (Y/N): ")) {
                lastName = tempLastName;
                middleName = tempMiddleName;
                firstName = tempFirstName;
                isNameConfirmed = true;
            } 
        }
        
        String[] admissionOptions = Student.getAdmissionTypes();
        String[] programmeOptions = Student.getProgrammeTypes();
        while (!isEnrollmentConfirmed) {
            
            String tempStudentID = promptStudentID();
            int tempAdmissionType = promptAdmission();
            int tempProgrammeType = promptProgramme();

            // preview enrollment using human-readable labels
            previewEnrollment = tempStudentID + ", "
                    + admissionOptions[tempAdmissionType]
                    + ", " + programmeOptions[tempProgrammeType];

            this.newLine(1);
            this.display("Enrollment  : " + previewEnrollment);  
            this.newLine(1);            
            
            if (this.promptYesNo("Is enrollment confirmed? (Y/N): ")) {
                studentID = tempStudentID;
                admissionType = tempAdmissionType;
                programmeType = tempProgrammeType;
                isEnrollmentConfirmed = true;
            }
        }
        
        this.newLine(1);
        
        try {
            // add student
            Student student = new Student(lastName, middleName, firstName,
                    studentID, admissionType, programmeType);
            if (manager.add(student)) {
                this.display("[OK] Student successfully added.");
                return true;
            } else { 
                this.display("[ERROR] Student not added.");
                return false; 
            }
        } catch (Exception e) {
            this.display("[ERROR] " + e.getMessage());
            return false;
        }
    } // END: add()

    private String promptStudentID() {
        this.newLine(1);
        while (true) {
            this.displayInline("Student ID  : ");
            String input = scanner.nextLine().trim();
            if (input.length() == 10) {
                return input;
            }
            this.display("[ERROR] Invalid Student ID format (must be 10 characters). Please try again.");
        }
    }

    private boolean promptYesNo(String aMessage) {
        this.displayInline(aMessage);
        String ans = scanner.nextLine().trim().toUpperCase();
        return "Y".equals(ans) || "YES".equals(ans);
    }

    private int promptMenuChoice(String aTitle, String[] aOptions) {
        this.newLine(1);
        this.display(aTitle);
        for (int i = 0; i < aOptions.length; i++) {
            this.display("  " + i + ": " + aOptions[i]);
        }
        int maxIndex = aOptions.length - 1;
        while (true) {
            this.displayInline("Choice (0~" + maxIndex + "): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 0 && choice <= maxIndex) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
                // Fall through to error message
            }
            this.display("[ERROR] Invalid choice. Please enter 0 to " + maxIndex + ".");
        }
    }

    private int promptAdmission() {
        return this.promptMenuChoice("Admission   : ", Student.getAdmissionTypes());
    }

    private int promptProgramme() {
        return this.promptMenuChoice("Programme   : ", Student.getProgrammeTypes());
    }
    
    private boolean promptDelete() {
        this.newLine(1);
        this.displayInline("Type \"DELETE\" to proceed: ");
        return "DELETE".equals(scanner.nextLine().trim().toUpperCase());
    }


    private void find() throws StudentManagementException {
        String studentID = promptStudentID();
        Student stu = manager.getStudentByID(studentID);
        this.display(this.renderStudent(stu));
    }

    private void edit() throws StudentManagementException {
        String studentID = promptStudentID();
        Student stu = manager.getStudentByID(studentID);
        this.newLine(1);
        this.display("Current record:");
        this.display(this.renderStudent(stu));
        this.newLine(1);
        this.display("Select field to edit:");
        this.display("  0: Active Status (YES/NO)");
        this.display("  1: Name (First / Middle / Last)");
        this.display("  2: Admission & Programme");
        this.display("  3: Completed Credits");
        this.display("  9: Cancel");
        this.displayInline("Choice: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "0" -> {
                this.displayInline("Set active status? (Y/N): ");
                String ans = scanner.nextLine().trim().toUpperCase();
                if ("Y".equals(ans) || "YES".equals(ans)) {
                    stu.setActiveStatus(true);
                    this.display("[OK] Active status updated to YES.");
                } else if ("N".equals(ans) || "NO".equals(ans)) {
                    stu.setActiveStatus(false);
                    this.display("[OK] Active status updated to NO.");
                } else {
                    this.display("[ERROR] Invalid input. No changes made.");
                }
            }
            case "1" -> {
                this.displayInline("Which name? (F=First, M=Middle, L=Last): ");
                String type = scanner.nextLine().trim().toUpperCase();
                this.displayInline("New value: ");
                String val = scanner.nextLine().trim();
                if (stu.setName(type, val)) {
                    this.display("[OK] Name updated: " + stu.getFullName());
                } else {
                    this.display("[ERROR] Invalid name field or blank value.");
                }
            }
            case "2" -> {
                int newAdmission = promptAdmission();
                int newProgramme = promptProgramme();
                if (stu.setAdmission(newAdmission) && stu.setProgramme(newProgramme)) {
                    this.display("[OK] Enrollment updated: " + stu.getEnrollmentInfo());
                } else {
                    this.display("[ERROR] Failed to update enrollment.");
                }
            }
            case "3" -> {
                this.displayInline("New completed credits (e.g. 12): ");
                String raw = scanner.nextLine().trim();
                try {
                    double newCredits = Double.parseDouble(raw);
                    if (stu.setCompletedCredits(newCredits)) {
                        this.display(String.format("[OK] Credits updated to %.1f.", stu.getCompletedCredits()));
                    } else {
                        this.display("[ERROR] Completed credits cannot be negative.");
                    }
                } catch (NumberFormatException e) {
                    this.display("[ERROR] Invalid number: " + raw);
                }
            }
            case "9" -> this.display("Edit cancelled.");
            default -> this.display("[ERROR] Invalid choice.");
        }
    }
    
    private void calculate() throws StudentManagementException {
        String studentID = promptStudentID();
        Student stu = manager.getStudentByID(studentID);
        this.newLine(1);
        this.display("Tuition Calculation:");
        this.display("  Fullname     : " + stu.getFullName());
        this.display("  Student ID   : " + stu.getStudentID());
        this.display("  Enrollment   : " + stu.getEnrollmentInfo());
        this.display("  Active Status: " + (stu.getActiveStatus() ? "YES" : "NO"));
        this.display(String.format("  Rate / Credit: HK$ %,.2f", stu.getTuitionRate()));
        this.display(String.format("  Total Credits: %.1f", stu.getCredits()));
        this.display(String.format("  Comp. Credits: %.1f", stu.getCompletedCredits()));
        if (stu.getActiveStatus()) {
            this.display(String.format("  Total Due    : HK$ %,.2f", stu.calculateTuition()));
        } else {
            this.display("  Total Due    : N/A - NOT IN ACTIVE STUDY");
        }
    }
    
    private void delete() throws StudentManagementException {
        String studentID = promptStudentID();
        delete(studentID);
    }
    
    private boolean delete(String aID) throws StudentManagementException {
        if (manager.getExistenceByID(aID)) {
            if (promptDelete()) {
                if (manager.deleteStudentByID(aID)) {
                    this.display("[OK] Student record deleted: " + aID);
                    return true;
                }
            } else {
                this.display("Cancelled by user.");
                return false;
            }
        } else {
            this.display("[ERROR] Student ID does not exist: " + aID);
        }
        return false;
    }

    private void save() {
        this.displayInline("File path [Enter for " + StudentManager.DEFAULT_CSV_FILE + "]: ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) {
            path = StudentManager.DEFAULT_CSV_FILE;
        }
        try {
            int count = manager.saveToFile(path);
            this.display("[OK] Saved " + count + " student record(s) to " + path);
        } catch (IOException e) {
            this.display("[ERROR] Failed to save file: " + e.getMessage());
        }
    }

    private void load() throws StudentManagementException {
        this.displayInline("File path [Enter for " + StudentManager.DEFAULT_CSV_FILE + "]: ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) {
            path = StudentManager.DEFAULT_CSV_FILE;
        }
        try {
            int count = manager.loadFromFile(path);
            this.display("[OK] Loaded " + count + " new student record(s) from " + path);
        } catch (IOException e) {
            this.display("[ERROR] Failed to load file: " + e.getMessage());
        }
    }

    private void seed() {
        int count = manager.loadSampleData();
        if (count < 0) {
            this.display("[INFO] Optional SampleData module is not installed.");
        } else {
            this.display("[OK] Loaded " + count + " sample student record(s).");
        }
    } 
    
    private List<String> renderStudent(Student aStudent) {
        List<String> result = new ArrayList<>();
        this.newLine(1);
        result.add("Student Information:");
        result.add("  Fullname     : " + aStudent.getFullName());
        result.add("  Enrollment   : " + aStudent.getEnrollmentInfo());
        result.add("  Credits      : " + String.format("%.1f / %.1f",aStudent.getCompletedCredits(), aStudent.getCredits()));
        result.add("  Active Status: " + (aStudent.getActiveStatus() ? "YES" : "NO"));
        
        return result;
    } 

    private void list() {
        List<Student> students = manager.getAllStudents();
        List<String> list = new ArrayList<>();
        int studentCount;
        
        if (!students.isEmpty()) {
            studentCount = 0;
            for (Student stu : students) {
                String studentID = stu.getStudentID();
                String fullname = stu.getFullName();
                list.add(studentID + " | " + fullname);
                studentCount++;
            }
            this.display(list);
            this.display("Total: " + studentCount + " student(s).");
        } else {
            this.display("[ERROR] No student found.");
        }
    }

    public static void main(String[] args){
        //System.out.println(System.getProperty("file.encoding"));
        SMART smart = new SMART();
        smart.start();
    }

}
