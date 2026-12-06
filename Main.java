package CA;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.Base64;

import javax.crypto.SecretKey;

public class Main {
    public static void main(String[] args)
    { 
        System.getProperty("user.dir");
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
                        String fileName = "";
                        while(true)
                        {
                            System.out.println("Enter the name of the file to encrypt:");
                            fileName = MenuUtil.keyboard.nextLine().trim();
                            if (fileName.isEmpty()) {
                                System.out.println("File name cannot be empty. Please try again.");
                                System.out.println();
                                continue;
                            } 
                            else if(!Files.exists(Path.of(fileName))) {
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
                                System.out.println();
                                System.out.println("File encrypted successfully. Encrypted file: " + encryptedFileName);
                                System.out.println("Encryption key: " + keyString);
                                System.out.println();
                                break;
                            }
                        }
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
                System.out.println();
                System.out.println("Enter a valid number for the menu choice (1-3):");
                System.out.println();
                menuChoice = -1; // Reset menuChoice to continue the loop
            } catch (NoSuchFileException e) {
                //Handle file not found error
                System.out.println();
                System.out.println("File not found. Please check the file name and try again.");
                System.out.println();
            } catch (IOException e) {
                //Handle file reading/writing errors
                System.out.println();
                System.out.println("File cannot be read or written: ");
                System.out.println();
            } catch (GeneralSecurityException e) {
                //Handle encryption/decryption errors
                System.out.println();
                System.out.println("Encryption failed");
                System.out.println();
            } catch (Exception e) {
                //Handle any other unexpected errors
                System.out.println();
                System.out.println("Error");
                System.out.println();
            }
            
        }
        while (menuChoice != 3);
    }
}
