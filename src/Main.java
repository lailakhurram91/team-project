import java.util.Scanner;
/**
 * Main class for the Word Analyser program.
 * Handles user input, input validation and menu selection.
 * @author Laila
 * @author x
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputHandler handler = new InputHandler();

        String wordanalyserinput; // creates variable outside loop so input accessed later
        while (true) { //runs a loop if wrong input, user prompted again
            System.out.println("Enter text for the word analyser");
            wordanalyserinput = scanner.nextLine();
            // input by user stored in 'wordanalyserinput' above

                if (handler.checkInput(wordanalyserinput)){
                break;}//only break loop when correct input entered
                       //this only happens if checkinput returns true

            }
            while (true) {
            System.out.println("Word Analyser Menu");
            System.out.println("1. Word Frequency");
            System.out.println("2. Word Statistics");
            System.out.println("3. Word Sort");
            System.out.println("4. Word Search");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

                   String menuInput = scanner.nextLine();//stores selected choice by user
            if (handler.checkMenuInput(menuInput)) {// sends menu input to input handler
                                                    //says if menu input valid number then convert
                int choice = Integer.parseInt(menuInput);// converts the valid menu input from String to int
                switch (choice) {// case runs after input handler coverts and validates input is a integer
                    //if anything other than number passes through input handler + returns error

            case 1:
                System.out.println("Word Frequency selected");
                break;
            case 2:
                System.out.println("Word Statistics selected");
                break;
            case 3:
                System.out.println("Word Sort selected");

                 break;
            case 4:
                System.out.println("Word Search selected");
                break;
            case 5:
                System.out.println("Exit selected");
                break;

                default://if input didnt match given cases
                    System.out.println("Invalid menu choice");
            }
        }


    }}}
