public class Product {
    
    private final String name;
    private final Double price;
    private final int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    // Need to add toString to fix print issue
    @Override
    public String toString() {
        return name + " - $" + price + " (" + quantity + " in stock)";
    }
}
