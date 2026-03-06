/*
    The base class for all items in the store.
    Satisfies: Inheritance, Accessors(Getters)/Mutators(Setters), Overloading, Overriding and Interfaces.
    I did not want to create more child classes because I wanted to keep it simple.
*/
public class Product implements Comparable<Product>{
    private String productId;
    private String name;
    private double price;
    private int quantity;

    //Full constructor for a product.
    public Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    //Overloaded constructer for products not yet in stock.
    public Product(String productId, String name, double price) {
        this(productId, name, price, 0);
    }

    // Getters and Setters
    public String getProductId() {return productId;}
    public double getPrice() {return price;}
    public void setPrice() {this.price = price;}
    public int getQuantity() {return quantity;}

    // Increases stock level.
    public void restock(int amount) {
        if (amount > 0) this.quantity += amount;
    }

    // Reduces the price by a percentage.
    public void applyDiscount(double percentage) {
        this.price -= (this.price * (percentage / 100));
    }

    // Required Override: Compares products based on unique ID.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return this.productId.equals(other.productId);
    }

    // Interface Implementation: Sorts products by price (Low to High).
    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    // Required Override: Standard readable format for the product.
    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f (Stock: %d)", productId, name, price, quantity);
    }
}
