import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String [] args){

        Inventory inventory = new Inventory();

        System.out.println("Hi! Welcome to the Product Inventory System");
        System.out.println("What's your name?: ");
        String name = scanner.nextLine();

        while (true) {
            System.out.println("\nPlease select one of the options below: ");
            System.out.println("1) to view all products");
            System.out.println("2) to add a product");
            System.out.println("3) to remove a product");
            System.out.println("(type 'q' to quit)");

            String input = scanner.nextLine();

            if(input.equalsIgnoreCase("q")) {
                System.out.println("Thanks for using Product Inventory System " + name + "!");
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Please enter 1, 2, or 3.");
                continue;
            }

            switch(choice) {
                case 1 -> inventory.listAllProducts();
                case 2 -> inventory.addProduct(scanner);
                case 3 -> inventory.removeProduct(scanner);
                default -> System.out.println("Invalid! Please select either 1, 2 or 3");
            }
        }
        scanner.close();
    }
}

