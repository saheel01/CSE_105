package Smart_Warehouse;

public class Main {

    public static void main(String[] args) {

        // Create cold storage box
        ColdBox box = new ColdBox(101, 500);

        // Set temperature
        box.adjustTemp(4);
    }
}