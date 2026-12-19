import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
// for Chinese character in scanner.
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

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

    private void display(String[] aStringArray){
        for (String line : aStringArray){
            System.out.println(line);
        }
    }

    private void display(String aString){
        System.out.println(aString);
    }

    private void displayInline(String[] aStringArray){
        for (String line : aStringArray){
            System.out.print(line);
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

        try (this.scanner) {
            this.display(welcomeStrings);
            this.newLine(1);
            this.display(menuStrings);
            this.newLine(1);
            
            while (isRunning) {
                this.exec(this.prompt());
            }
        } catch (Exception e) {
            this.display("[ERROR] " + e.getMessage());
        }
    }

    private void exec(String aCommand){
        boolean useNewline = true;
        LocalDateTime now = LocalDateTime.now();
        switch (aCommand) {
            // business related commands
            case "" -> useNewline = false;
            case "ADD","CREATE" -> this.add();
            case "CALCULATE","CALC"         -> this.display("[TODO] Calculate tuition");
            case "DELETE","DEL","REMOVE"    -> this.display("[TODO] Delete student");
            case "EDIT","MODIFY","UPDATE"   -> this.display("[TODO] Edit student");
            case "FIND","SEARCH","WHOIS"    -> this.display("[TODO] Find student");
            case "LIST","LS"    -> this.display("[TODO] List students");

            // other commands
            
            case "CLS", "CLEAR" -> {
                System.out.print("\033[H\033[2J"); // TODO: fix - broken on Windows 10
                System.out.flush();
                this.display(this.menuStrings);
            } 
            case "DATE"         -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            case "DATETIME"     -> this.display(now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            case "TIME","NOW"   -> this.display(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            case "HELP", "?"    -> this.display(this.menuStrings);
            case "MAINTENANCE"  -> this.display("[TODO] Maintenance mode");
            case "TEST"         -> this.display("[OK] SYSTEM RESPONSIVE.");
            case "VERSION","VER"-> this.display("[TODO] Version info");
            case "EXIT","QUIT","SHUTDOWN" -> {
                this.display(goodbyeStrings);
                this.isRunning = false;
            }
            default -> {this.display("[ERROR] UNKNOWN COMMAND: " + aCommand + ".");
                        this.display("Type HELP or ? for command list.");}
        }
        if (useNewline) {
            this.newLine(1);
        }
    }
    
    private boolean add(){
        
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
            
            this.display("Admission   : ");
            this.display("  0: Undergraduate");
            this.display("  1: Graduate");
            while (true) {
                String input = scanner.nextLine().trim();
                if ("0".equals(input)) { _admissionType = 0; break; }
                if ("1".equals(input)) { _admissionType = 1; break; }
                this.display("[ERROR] Invalid admission type. Try again.");
            }

            this.display("Programme   : ");
            this.display("  0: HUMANITIES");
            this.display("  1: SCIENCES");
            this.display("  2: BUSINESS");
            while (true) {
                String input = scanner.nextLine().trim();
                if ("0".equals(input)) { _programmeType = 0; break; }
                if ("1".equals(input)) { _programmeType = 1; break; }
                if ("2".equals(input)) { _programmeType = 2; break; }
                this.display("[ERROR] Invalid programme type. Try again.");
            }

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
    }
    
    public static void main(String[] args){
        //System.out.println(System.getProperty("file.encoding"));
        SMART smart = new SMART();
        smart.start();
    }

}
