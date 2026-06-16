package Daily_Sales_Log;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        // Array containing weekly sales
        double[] sales = {
                1000, 1200, 900,
                1500, 1800, 1300, 1700
        };

        try (
                // Create writer object
                BufferedWriter bw =
                        new BufferedWriter(
                                new FileWriter("weekly_sales.txt"))
        ) {

            // Write each sale value to file
            for (double s : sales) {

                bw.write(String.valueOf(s));
                bw.newLine();
            }

            System.out.println("File saved.");

        } catch (IOException e) {

            System.out.println(e);
        }
    }
}