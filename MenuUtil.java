package CA;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class MenuUtil {
    //Reusable menu display method
    public static void displayMenu(String[] menuOptions, String menuTitle) {
        System.out.println(menuTitle);
        System.out.println("Please choose from one of the following menu options: ");
        for (String option: menuOptions){
            System.out.println(option);
        }
    }

    //method to get user choice from a menu
    public static int getMenuChoice(int numOptions){
        Scanner keyboard = new Scanner(System.in);
        int choice = keyboard.nextInt();
        while (choice < 0 || choice >= numOptions) {
            System.out.printf("Please enter a valid option (1-%d)\n", numOptions);
            choice = keyboard.nextInt();

        }
        return choice;
    }

    // validation methods
    public static boolean checkString(String inputString){
        String stringPattern = "[a-zA-Z]+";
        if (inputString.matches(stringPattern)){
            return true;
        }
        return false;
    }

    public static boolean checkBinary(String inputString){
        String stringPattern = "[10]+";
        if (inputString.matches(stringPattern)){
            return true;
        }
        return false;
    }

    public static void printLine()
    {
        for(int i = 0; i< 30; i++)
        {
            System.out.print("-");
        }
        System.out.println();
    }

    //encryption

    //decryption
    
    //reading file
    public static String getText()throws IOException {
        String txt = Files.readString(Path.of("decryptme.txt"));

        try (BufferedReader br = new BufferedReader(new FileReader(txt))) {
            String Line;
            StringBuilder sb = new StringBuilder();
            while ((Line = br.readLine()) != null) {
                sb.append(Line).append("\n");
            }
        } catch (FileNotFoundException e) {
            System.out.println();
        } catch (IOException e) {
            System.out.println("read error");
        }
        String result = txt.toString();
        return result;
    }
}
