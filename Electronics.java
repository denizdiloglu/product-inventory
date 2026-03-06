/*
    Represents electronic goods.
    Meaningfully exhibits a "kind-of" relationship with product
*/
public class Electronics extends Product{
    private int warrantyMonths;
    
    public Electronics(String id, String name, double price, int qty, int warrantyMonths) {
        super(id, name, price, qty);
        this.warrantyMonths = warrantyMonths;
    }

    // Checks if the item is eligible for a protection plan.
    public boolean needsProtectionPlan() {
        return this.getPrice() > 500.0 && warrantyMonths < 12;
    }

    @Override
    public String toString() {
        return super.toString() + " [Warranty: " + warrantyMonths + " months]";
    }
}
