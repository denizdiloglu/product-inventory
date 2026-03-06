/*
    Represents apparel products.
*/
public class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(String id, String name, double price, int qty, String size, String material) {
        super(id, name, price, qty);
        this.size = size;
        this.material = material;
    }

    // Determines if the material is premium.
    public boolean isPremiumMaterial() {
        return material.equalsIgnoreCase("Silk") || material.equalsIgnoreCase("Cashmere");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Size: %s, Material: %s]", size, material);
    }
}
