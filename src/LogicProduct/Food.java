package LogicProduct;
import Interfaces.*;

public class Food extends Product implements Perishable {
    public Food(String name, double price) {
        super(name, price);
    }

    public void calculateStorageCondition() {
        System.out.println("Product " + name + " store in the refrigerator.");
    }

    public void checkExpiry() {
        System.out.println("Checking expiration date for food item: " + name);
    }
}
