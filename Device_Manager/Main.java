package Device_Manager;
public class Main {

    public static void main(String[] args) {

        // Store different objects
        ElectronicDevice[] devices = {
                new Printer(),
                new ScannerDevice()
        };

        for (ElectronicDevice d : devices) {

            d.powerOn();
        }
    }
}