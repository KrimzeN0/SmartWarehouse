public class SmartWarehouse {
    public static void main(String[] args) {
        Product product = new Product("Laptop", 999.99);
        System.out.println(product);
        Product[] inventory = {
                new Product("MacBook Ari M2",1199.99),
                new Product("iPhone 15 Pro",800.99),
                new Product("MagicMousw", 399.99)
        };
        for(Product item:inventory){
            System.out.println(item);
        }
    }
}
class Product{
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String toString(){
        return String.format("Product: %s, Price: $%.2f",name, price);
    }
}
