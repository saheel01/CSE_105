package Product_Inventory;
public class Main {

    public static void main(String[] args) {

        Electronics[] inventory = {

                new Electronics(
                        "Laptop", 1000),

                new Electronics(
                        "Phone", 800)
        };

        for (Electronics e : inventory) {

            e.applyDiscount(10);
            e.display();
        }
    }
}