public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Money money = new Money();
        CoffeeMaker coffeeMaker = new CoffeeMaker();

        menu.showMenu();
        int choice = menu.chooseDrink();

        String drink = "";
        double price = 0.0;

        switch (choice) {
            case 1 -> { drink = "Espresso"; price = 2.20; }
            case 2 -> { drink = "Latte"; price = 3.70; }
            case 3 -> { drink = "Cappuccino"; price = 3.50; }
            default -> {
                System.out.println("Invalid choice. Try again.");
                return;
            }
        }

        if (money.processPayment(price)) {
            coffeeMaker.brewCoffee(drink);
        }
    }
}
