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
        //"CLS            Clear the screen",
        //"VER            Display version information",
        "HELP / ?       Display this menu",
        "EXIT           Exit this program",
        "********************************************",
        "For more information, please use readme.md"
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

    private void exec(String aCommand){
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

            // other commands
            case "DATE","DAY"   -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            case "DATETIME"     -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            case "TIME","NOW"   -> this.display(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            case "HELP", "?"    -> this.display(this.menuStrings);
            case "TEST"         -> this.display("[OK] SYSTEM RESPONSIVE.");
            case "VERSION","VER"-> this.display("[TODO] Version info");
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
        boolean isEnrollmentConfimred = false;
        
        String lastName = "";
        String middleName = "";
        String firstName = "";
        //String chineseName;
        
        String studentID = "";
        int admissionType = -1;
        int programmeType = -1;
        
        String previewName;
        String previewEnrollment;
        
        while (!isNameConfirmed) {
            
            String _firstName = "";
            String _middleName;
            String _lastName;
            
            this.newLine(1);

            this.displayInline("Last name   : ");
            _lastName = scanner.nextLine().trim().toUpperCase();  
            this.displayInline("Middle name : ");
            _middleName = scanner.nextLine().trim();

            // This project assumes that a firstname is mandatory for everyone.
            while ("".equals(_firstName)) {
                this.displayInline("First name  : ");
                _firstName = scanner.nextLine().trim();
            }
            
            // preview fullname
            previewName = ((!"".equals(_lastName)) ? (_lastName + ", ") : "")
                        + _firstName
                        + ((!"".equals(_middleName)) ? (" " + _middleName + " ") : "");

            this.newLine(1);
            this.display("Fullname    : " + previewName);  
            this.newLine(1);

            this.displayInline("Is name confirmed? (Y/N): ");
            if ("Y".equals(scanner.nextLine().trim().toUpperCase())){
                lastName = _lastName;
                middleName = _middleName;
                firstName = _firstName;
                isNameConfirmed = true;
            }
        }
        
        while (!isEnrollmentConfimred) {
            
            String _studentID = "";
            int _admissionType;
            int _programmeType;
            
            this.newLine(1);
            
            while ("".equals(_studentID)) {
                this.displayInline("Student ID  : ");
                _studentID = scanner.nextLine().trim();
            }
            
            _admissionType = promptAdmission();

            _programmeType = promptProgramme();

            // preview enrollment
            previewEnrollment = _studentID + ", " 
                    + _admissionType 
                    + ", " +  _programmeType;

            this.newLine(1);
            this.display("Enrollment  : " + previewEnrollment);  
            this.newLine(1);            
            
            this.displayInline("Is enrollment confirmed? (Y/N): ");
            if ("Y".equals(scanner.nextLine().trim().toUpperCase())){
                studentID = _studentID;
                admissionType = _admissionType;
                programmeType = _programmeType;
                isEnrollmentConfimred = true;
            }
        }
        
        this.newLine(1);
        
        try {
            // add student
            Student student = new Student(lastName,middleName,firstName,
                    studentID,admissionType,programmeType);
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
        this.displayInline("Student ID  : ");
        while (true) {
            String input = scanner.nextLine().trim();
            if (input.length() == 10) {
                return input;
            }
            this.display("[ERROR] Invalid Student ID format. Please try again.");
        }
    }

    private int promptAdmission() {
        this.newLine(1);
        this.display("Admission   : ");
        this.display("  0: Undergraduate");
        this.display("  1: Graduate");
        this.displayInline("Choice (0~1): ");
        while (true) {
            String input = scanner.nextLine().trim();
            if ("0".equals(input)) { return 0; }
            if ("1".equals(input)) { return 1; }
            this.display("[ERROR] Invalid admission type. Please try again.");
        }
    }

    private int promptProgramme() {
        this.newLine(1);
        this.display("Programme   : ");
        this.display("  0: HUMANITIES");
        this.display("  1: SCIENCES");
        this.display("  2: BUSINESS");
        this.displayInline("Choice (0~2): ");
        while (true) {
            String input = scanner.nextLine().trim();
            if ("0".equals(input)) { return 0; }
            if ("1".equals(input)) { return 1; }
            if ("2".equals(input)) { return 2; }
            this.display("[ERROR] Invalid programme type. Please try again.");
        }
    }
    
    private boolean promptDelete() {
        this.newLine(1);
        this.displayInline("Type \"DELETE\" to proceed: ");
        return "DELETE".equals(scanner.nextLine().trim().toUpperCase());
    }
    
    private String titleCaseConverter(String aString) {
        throw new UnsupportedOperationException("Not implemented yet.");
        // e.g. for first/middle name with spaces, convert starting letters to uppercase
    }

    private void find(){
        String studentID = promptStudentID();
        if (manager.getExistenceByID(studentID)) {
            this.display(this.renderStudent(studentID));
        } else {
            this.display("[ERROR] Student ID does not exist. Please Please try again.");
        }
    }

    private Student find(String aID) {
        Student student = manager.getStudentByID(aID);
        return student;
    }

    private void edit() {
        throw new UnsupportedOperationException("Not implemented yet.");
        // sub menu options, e.g. 
        //0. Enrollment status (isActiveStudent), 
        //1. Change Name, 
        //2. Change Admission/Programme, 
        //3. Change Credits.
    }
    
    private void calculate() {
        throw new UnsupportedOperationException("Not implemented yet.");        
    }
    
    private void delete() {
        String studentID = promptStudentID();
        delete(studentID);
    }
    
    private boolean delete(String aID) {
        if (manager.getExistenceByID(aID)) {
            if (promptDelete()) {
                return manager.deleteStudentByID(aID);
            } else {
                this.display("Cancelled by user.");
                return false;
            }
        }
        return false;
    }

    private List<String> renderStudent(String aID) {
        return renderStudent(find(aID));
    } 
    
    private List<String> renderStudent(Student aStudent) {
        List<String> result = new ArrayList<>();
        
        result.add(aStudent.getStudentID() + " | " + aStudent.getFullName());
        result.add(aStudent.getEnrollmentInfo());
        result.add("ACTIVE STUDENT STATUS: " + (aStudent.getActiveStatus() ? "YES" : "NO"));
        
        return result;
    } 

    private void list() {
        List<Student> students = manager.getAllStudents();
        List<String> list = new ArrayList<>();
        int studentCount;
        
        if (!students.isEmpty()) {
            studentCount = 0;
            for (Student stu : students) {

                String fullname = stu.getFullName();
                String studentID = stu.getStudentID();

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
