import java.util.ArrayList;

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
        System.out.println("Here are all the products: " + products);

        if(products.isEmpty()) {
            System.out.println("There are no products left in the store");
        } else {
            for (Product product : products) {
                System.out.println("-" + product);
            }
        }
    }

    void addProduct()  {
        System.out.println("What product do you want to add?: ");
        String name = Main.scanner.nextLine();

        System.out.println("What is the price of " + name + "?");
        Double price = Main.scanner.nextDouble();

        System.out.println("How many are available?: ");
        int quantity = Main.scanner.nextInt();


        products.add(new Product(name, price, quantity));
        System.out.println(name + " was added to the store!");
        System.out.println("Current products in store now: " + products);
    }
    
    void removeProduct() {
        System.out.println("Which product do you want to remove?: ");
        String remove = Main.scanner.nextLine();

        if (products.contains(remove)) {
            System.out.println("You've removed " + remove);

            products.remove(remove);
            System.out.println("Here's updated products: " + products);
        } else {
            System.out.println("\nInvalid. Select one product please");
            System.out.println(products);
        }
    }
    

    
}
