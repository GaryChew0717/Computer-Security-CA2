package CA;

import java.util.Base64;
import java.util.InputMismatchException;
import java.util.Scanner;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.security.*;

import CA.MenuUtil;

public class Main {
    public static void main(String[] args) throws Exception
    {
        Scanner keyboard = new Scanner(System.in);
        String plainText = keyboard.nextLine();
        
        //generate key for an AES encryption
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);//key size

        //Secret key
        SecretKey secretKey = keyGenerator.generateKey();

        //AES cipher instance
        Cipher cipher = Cipher.getInstance("AES");
        
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        //start encryption
        byte [] encryptedBytes = cipher.doFinal(plainText.getBytes());

        // Encode the encrypted bytes to a Base64 string
        String encryptedString = Base64.getEncoder().encodeToString(encryptedBytes);
        System.out.println("Encrypted text using AES: " + encryptedString);

        //Decoding
        //initialize the cipher for decryption
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        //start decryption
        byte [] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedString));

        // Convert the decrypted bytes back to a string
        String decryptedString = new String(decryptedBytes);
        System.out.println("Decrypted text using AES: " + decryptedString);


        
                String[] menuOptions = {
                "0. Exit",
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
                    default:
                        break;
                }
            } catch (InputMismatchException e) {
                //Handle unexpected input e.g. a letter
                System.out.println("Please enter a valid option");
            }
        }
        while (menuChoice != 0);
    }
}
