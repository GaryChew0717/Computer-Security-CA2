package CA;

import java.util.Scanner;

public class MenuUtil {

    static Scanner keyboard = new Scanner(System.in);

    //Reusable menu display method
    public static void displayMenu(String[] menuOptions, String menuTitle) 
    {
        System.out.println();
        MenuUtil.dashLine();
        System.out.println(menuTitle);
        MenuUtil.dashLine();
        System.out.println("Please choose from one of the following menu options: ");
        for (String option: menuOptions){
            System.out.println(option);
        }
        MenuUtil.dashLine();
        System.out.println();
    }

    //method to get user choice from a menu
    public static int getMenuChoice(int numOptions)
    {
        int choice = Integer.parseInt(keyboard.nextLine().trim());
        while (choice < 1 || choice > numOptions) {
            System.out.printf("Please enter a valid option (1-%d)\n", numOptions);
            choice = Integer.parseInt(keyboard.nextLine().trim());
        }
        return choice;
    }

    public static void dashLine() {
        System.out.println("----------------------------------------------------------------");
    }
}
