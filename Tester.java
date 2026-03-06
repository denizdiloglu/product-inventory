import java.util.ArrayList;
import java.util.Collections;

/*
 PROBLEM DESCRIPTION:
 This program manages an inventory for an E-Commerce platform. It utilizes a
 hierarchy where Electronics and Clothing are subclasses of a general Product.
 The system stores items in an ArrayList, sorts them by price using the
 Comparable interface, and validates uniqueness via the equals() method.
 */
public class Tester {
    public static void main(String[] args) {
        ArrayList<Product> inventory = new ArrayList<>();

        Product shirt = new Clothing("C101", "Summer Tee", 25.00, 100, "M", "Cotton");
        Product laptop = new Electronics("E202", "Pro Laptop", 1200.00, 5, 6);
        Product book = new Product("B303", "Java Guide", 50.00); // Overloaded constructor

        inventory.add(shirt);
        inventory.add(laptop);
        inventory.add(book);

        System.out.println("--- Initial Inventory ---");
        for (Product p : inventory) System.out.println(p);

        // Demonstrate Meaningful Methods
        System.out.println("\n All Items in the Inventory are on clearance!. There will be 20% clearance discount on the original prices...");
        for (Product p : inventory) {
            p.applyDiscount(20.0);
        }

        // Demonstrate Sorting (Interface)
        Collections.sort(inventory);
        System.out.println("\n--- Inventory Sorted by Price (Low to High) ---");
        for (Product p : inventory) System.out.println(p);

        // Demonstrate Equals Overriding
        Product duplicate = new Product("C101", "Old Shirt", 5.00);
        System.out.println("\nIs ID C101 already in system? " + shirt.equals(duplicate));

        // Demonstrate specific subclass logic
        System.out.println("Laptop needs protection plan? " + ((Electronics)laptop).needsProtectionPlan());
    }
}
