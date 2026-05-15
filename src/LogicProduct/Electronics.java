package LogicProduct;

import Interfaces.Chargeable;

public class Electronics extends Product implements Chargeable {
    public Electronics(String name, double price) {
        super(name, price);
    }

    public void calculateStorageCondition() {
        System.out.println("Product " + name + " store in a dry place.");
    }

    public void charging(){
        System.out.println("Charging battery for device: "+name);
    }
}
