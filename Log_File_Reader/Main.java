package Log_File_Reader;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> errors =
                new ArrayList<>();

        try {

            Scanner sc =
                    new Scanner(
                            new File("server.log"));

            while (sc.hasNextLine()) {

                String line =
                        sc.nextLine();

                // Store only ERROR lines
                if (line.contains("ERROR")) {

                    errors.add(line);
                }
            }

            sc.close();

            System.out.println(errors);

        }

        catch (FileNotFoundException e) {

            System.out.println(
                    "File not found");
        }
    }
}