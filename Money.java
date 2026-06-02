import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Money {
    public boolean processPayment(double price) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Insert money (price: %.2f euro): ", price);

        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a number like 2.50");
            scanner.next();
        }

        double paid = scanner.nextDouble();

        if (paid >= price) {
            double change = paid - price;
            BigDecimal bd = BigDecimal.valueOf(change).setScale(2, RoundingMode.HALF_UP);
            System.out.println("Thank you! Your change is: " + bd + " euro");
            return true;
        } else {
            System.out.println("Not enough money. Order canceled.");
            return false;
        }
    }
}
