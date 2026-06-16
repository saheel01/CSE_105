package Duplicate_Finder;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // names with one duplicate
        ArrayList<String> guests = new ArrayList<>();

        guests.add("Saheel");
        guests.add("Denish");
        guests.add("Ukesh");
        guests.add("Saheel");

        // Compare each name with others
        for (int i = 0; i < guests.size(); i++) {

            for (int j = i + 1; j < guests.size(); j++) {

                if (guests.get(i)
                        .equals(guests.get(j))) {

                    System.out.println(
                            "Duplicate: "
                                    + guests.get(i));
                }
            }
        }
    }
}