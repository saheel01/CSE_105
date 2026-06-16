package Config_Loader;

import java.io.*;

public class Main {

    // Read config file
    static void readConfig()
            throws FileNotFoundException {

        File file =
                new File("config.txt");

        if (!file.exists()) {

            throw new FileNotFoundException();
        }

        System.out.println(
                "Config loaded");
    }

    // Create default file
    static void createDefaultConfig()
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(
                                "config.txt"));

        bw.write(
                "Default Configuration");

        bw.close();

        System.out.println(
                "Default file created");
    }

    public static void main(String[] args) {

        try {

            readConfig();

        } catch (FileNotFoundException e) {

            try {

                createDefaultConfig();

            } catch (IOException ex) {

                System.out.println(ex);
            }
        }
    }
}