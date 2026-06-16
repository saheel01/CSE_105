package Smart_Warehouse;

class ColdBox extends StorageUnit implements Refrigerated {

    int temperature;

    ColdBox(int id, double capacity) {
        super(id, capacity);
    }

    // Set temperature
    public void adjustTemp(int t) {
        temperature = t;
        System.out.println("Temperature set to " + t + "°C");
    }
}
