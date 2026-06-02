import java.util.Scanner;

public class Menu {
    public void showMenu() {
        System.out.println("Select a drink:");
        System.out.println("1. Espresso  - 2.20 euro");
        System.out.println("2. Latte     - 3.70 euro");
        System.out.println("3. Cappuccino- 3.50 euro");
    }

    public int chooseDrink() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input drink number (1-3): ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number like 1, 2, or 3");
            scanner.next();
        }

        return scanner.nextInt();//result:1 or 2 or 3
    }
}
