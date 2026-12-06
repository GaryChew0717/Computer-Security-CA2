package CA;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;

import javax.crypto.SecretKey;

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
                        encryption();
                        break;
                    case 2:
                        // Handle file decryption
                        decryption();
                        break;
                    case 3:
                        System.out.println("Exiting the application.");
                        break;
                    default:
                        break;
                }
            } catch (NumberFormatException e) {
                //Handle unexpected input e.g. a letter
                System.out.println();
                System.out.println("Enter a valid number for the menu choice (1-3):");
                System.out.println();
                menuChoice = -1; // Reset menuChoice to continue the loop
            } catch (IllegalArgumentException e) {
                //Handle invalid key format
                System.out.println();
                System.out.println("Invalid encryption key format. Please check the key and try again.");
                System.out.println();
            // } catch (NoSuchFileException e) {
            //     //Handle file not found error
            //     System.out.println();
            //     System.out.println("File not found. Please check the file name and try again.");
            //     System.out.println();
            } catch (IOException e) {
                //Handle file reading/writing errors
                System.out.println();
                System.out.println("File cannot be read or written. Please check the file and try again.");
                System.out.println();
            } catch (GeneralSecurityException e) {
                //Handle encryption/decryption errors
                System.out.println();
                System.out.println("Encryption/Decryption failed. Please check the file and try again.");
                System.out.println();
            } catch (Exception e) {
                //Handle any other unexpected errors
                System.out.println();
                System.out.println("An unexpected error occurred. Please try again.");
                System.out.println();
            }
            
        }
        while (menuChoice != 3);
    }

    public static void encryption() throws IOException, GeneralSecurityException
    {
        String fileName = "";
        while(true)
        {
            promptForFileName("encrypt");
            MenuUtil.dashLine();
            System.out.println();
            fileName = MenuUtil.keyboard.nextLine().trim();
            if (fileName.isEmpty()) {
                System.out.println();
                System.out.println("File name cannot be empty. Please try again.");
                System.out.println();
                continue;
            } 
            else if(!Files.exists(Path.of(fileName))) {
                System.out.println();
                System.out.println("File not found. Please check the file name and try again.");
                System.out.println();
                continue;
            }
            else {
                String fileContent = FileUtil.getText(fileName);
                SecretKey secretKey = AESUtil.generateKey();
                String encryptedContent = AESUtil.encrypt(fileContent, secretKey);
                String encryptedFileName = fileName + ".encrypted";
                String keyString = AESUtil.getKeyString(secretKey);
                
                FileUtil.writeText(encryptedFileName, encryptedContent);
                MenuUtil.dashLine();
                System.out.println("File encrypted successfully. Encrypted file: " + encryptedFileName);
                System.out.println("Encryption key: " + keyString);
                System.out.println();
                MenuUtil.dashLine();
                break;
            }
        }
    }

    public static void decryption() throws IOException, GeneralSecurityException
    {
        String fileName = "";
        while(true)
        {
            promptForFileName("decrypt");

            MenuUtil.dashLine();
            System.out.println();
            fileName = MenuUtil.keyboard.nextLine().trim();
            if (fileName.isEmpty()) {
                System.out.println();
                System.out.println("File name cannot be empty. Please try again.");
                System.out.println();
                continue;
            } 
            else if(!Files.exists(Path.of(fileName))) {
                System.out.println();
                System.out.println("File not found. Please check the file name and try again.");
                System.out.println();
                continue;
            }
            else if(!fileName.endsWith(".encrypted")) {
                System.out.println("Invalid file format. Please provide a file with the '.encrypted' extension.");
                System.out.println();
                continue;
            }
            else {
                System.out.println();
                MenuUtil.dashLine();
                String encryptedContent = FileUtil.getText(fileName);
                System.out.println("Enter the encryption key:");
                MenuUtil.dashLine();
                System.out.println();
                String keyString = MenuUtil.keyboard.nextLine().trim();
                System.out.println();
                SecretKey secretKey = AESUtil.getKeyFromString(keyString);
                String decryptedContent = AESUtil.decrypt(encryptedContent, secretKey);
                String decryptedFileName = fileName + ".decrypted";
                
                FileUtil.writeText(decryptedFileName, decryptedContent);
                System.out.println("File decrypted successfully. Decrypted file: " + decryptedFileName);
                break;
            }
        }
    }

    public static void promptForFileName(String action) {
        System.out.println();
        MenuUtil.dashLine();
        System.out.printf("Enter the name of the file to %s:\n", action);
    }
}
