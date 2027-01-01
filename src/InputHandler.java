
public class InputHandler {
   public boolean checkInput(String wordanalyserinput)
   //we use boolean to return true or false to main
    {
       try {
           if (wordanalyserinput.equals("")) {
               throw new InvalidInputException("Word input cannot be empty.");
           }
           if (wordanalyserinput.length() < 2) {
               throw new InvalidInputException("Word input must be atleast 2 letters long.");
           }
           for (int i = 0; i < wordanalyserinput.length(); i++) {
               char character = wordanalyserinput.charAt(i);
               if (!Character.isLetter(character) && character != ' ') {
                   throw new InvalidInputException("Please enter words only.");
               }
           }
           return true;//boolean returns true to main

       }catch (InvalidInputException a) {
           System.out.println(a.getMessage());
           return false;//boolean returns false to main
       }
       }
       public boolean checkMenuInput(String menuInput)
       //we use boolean to return true or false to main
       {
           try {
               Integer.parseInt(menuInput);//converts user input (string format) to integer
               return true;//if conversion works , returns true, main carries onto cases.
           }catch (NumberFormatException a) {//if conversion doesnt work eg user enter word, returns false
               System.out.println("Please enter a number for the menu choice.");
               return false;
           }
       }

       }

