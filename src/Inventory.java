import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Inventory {
    
    private final ArrayList<Product> products;

    public Inventory(){
        products = new ArrayList<>();

        products.add(new Product("Milk", 12.0, 2));
        products.add(new Product("Eggs", 12.0, 2));
        products.add(new Product("Bread", 12.0, 2));
        products.add(new Product("Flour", 12.0, 2));
        products.add(new Product("Sugar", 12.0, 2));
    }

    void listAllProducts() {
        if(products.isEmpty()) {
            System.out.println("There are no products left in the store");
        } else {
            System.out.println("\nAvailable products: ");
            for (Product product : products) {
                System.out.println("-" + product);
            }
        }
    }

    // add scanner to parameter instead of referencing from main
    void addProduct(Scanner scanner)  {
        System.out.println("What product do you want to add?: ");
        String name = Main.scanner.nextLine();

        System.out.println("What is the price of " + name + "?");
        double price;

        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price!");
            return;
        }

        System.out.println("How many are available?: ");
        int quantity;

        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity!");
            return;
        }

        products.add(new Product(name, price, quantity));
        System.out.println(name + " was added to the store!");
    }
    
    void removeProduct(Scanner scanner) {
        System.out.println("Which product do you want to remove?: ");
        String remove = scanner.nextLine();

        // need to use iterator since removing an item from list
        Iterator<Product> iterator = products.iterator();

        // need to search by matching to products name
        boolean found = false;
        while(iterator.hasNext()) {
            Product product = iterator.next();
            if(product.getName().equalsIgnoreCase(remove)) {
                products.remove(product);
                found = true;
                System.out.println(remove + " was removed!");
                break;
            }
        }

        if(!found) {
            System.out.println("No product was found: " + remove);
        }
    }
}
