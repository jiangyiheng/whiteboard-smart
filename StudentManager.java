import java.util.*;

public class StudentManager{
    public StudentManager(){
        Scanner input = new Scanner(System.in);
        while (true){
            // cli menu implementation
            System.out.println("Welcome to StudentManager"); 
            this.MainMenu();
            String line = input.nextLine().trim();
            int choice = Integer.parseInt(line);
        }
    }

    public void MainMenu(){
        String PromptString = "Choose an option (0-9): ";
        System.out.println(PromptString);
    }
}