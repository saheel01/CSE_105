package Student_Grade_Filter;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Store student scores
        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(95);
        scores.add(70);
        scores.add(30);

        // Check each score
        for (int score : scores) {

            if (score >= 90) {
                System.out.println("Distinction");
            }

            else if (score >= 40) {
                System.out.println("Pass");
            }

            else {
                System.out.println("Fail");
            }
        }
    }
}