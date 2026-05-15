import LogicProduct.*;
import Interfaces.*;

public class SmartWarehouse {
    public static void main(String[] args) {
        Product[] inventory = {
                new Electronics("MacBook Ari M2",1199.99),
                new Food("Milk",5.50),
                new Electronics("iPhone", 699.90)
        };
        for (Product item : inventory) {
            System.out.println(item);
            item.calculateStorageCondition();
            if (item instanceof Chargeable) {
                Chargeable device = (Chargeable) item;
                device.charging();
            }
            if (item instanceof Perishable) {
                Perishable device = (Perishable) item;
                device.checkExpiry();
            }
            System.out.println("---");
        }
    }
}

