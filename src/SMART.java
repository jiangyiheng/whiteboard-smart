import java.util.Scanner;

public class SMART{

    private final StudentManager manager = new StudentManager();
    private final Scanner scanner = new Scanner(System.in);
    private boolean isRunning = true;

    private final String[] welcomeStrings = {
        "================================================================================",
        "|                                    SMaRT                                     |",
        "|                    Student Management and Record Tracker                     |",
        "================================================================================"
    };
    private final String[] menuStrings = {
        //"For details about a command, type HELP <command>",
        "Available commands:",
        "ADD            Add a student record",
        "LIST           List all student records",
        "FIND           Find a student record",
        "EDIT           Edit a student record",
        "DEL            Delete a student record",
        "CALC           Calculate a student's tuition",
        "EXIT           Exit this program",
        "For more information, please refer to readme.md"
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
            System.out.print(". ");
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
                this.newLine(1);
            }
        }
        finally {
            this.scanner.close();
        }
    }

    private void exec(String aCommand){
        switch (aCommand) {
            case ""     -> {}
            case "HELP", "?"    -> this.display(this.menuStrings);
            case "ADD"          -> this.display("[TODO] Add student");
            case "LIST","LS"    -> this.display("[TODO] List students");
            case "FIND","SEARCH"-> this.display("[TODO] Find student");
            case "EDIT","MODIFY"-> this.display("[TODO] Edit student");
            case "DEL","DELETE" -> this.display("[TODO] Delete student");
            case "CALC","CALCULATE" -> this.display("[TODO] Calculate tuition");
            case "MAINTENANCE"      -> this.display("[TODO] Maintenance mode");
            case "EXIT","QUIT","SHUTDOWN" -> {
                this.display("Exiting SMaRT...");
                this.isRunning = false;
            }
            default -> this.display("Unknown command: " + aCommand + ". Please try again.");
        }
    }
    
    public static void main(String[] args){
        SMART smart = new SMART();
        smart.start();
    }

}
