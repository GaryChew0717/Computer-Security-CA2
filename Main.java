package CA;

import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args)
    { 
                String[] menuOptions = {
                "1. Encrypt a File",
                "2. Decrypt a File",
                "3. Quit the application"
        };

        int menuChoice = -1;
        do {
            //Display the menu
            MenuUtil.displayMenu(menuOptions, "Encryption Menu");
            try {
                //Get user input
                menuChoice = MenuUtil.getMenuChoice(menuOptions.length);
                switch (menuChoice) {
                    case 1:
                        // Handle file encryption
                        break;
                    case 2:
                        // Handle file decryption
                        break;
                    case 3:
                        System.out.println("Exiting the application.");
                        break;
                    default:
                        break;
                }
            } catch (NumberFormatException e) {
                //Handle unexpected input e.g. a letter
                System.out.println("Enter a valid number for the menu choice (1-3):");
                menuChoice = -1; // Reset menuChoice to continue the loop
            }
        }
        while (menuChoice != 3);
    }
}
