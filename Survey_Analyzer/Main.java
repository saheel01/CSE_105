package Survey_Analyzer;

public class Main {

    public static void main(String[] args) {

        // Survey responses
        int[] responses = {
                1,2,3,4,5,
                4,3,2,1,5
        };

        // Frequency array
        int[] freq = new int[6];

        // Count ratings
        for (int r : responses) {

            freq[r]++;
        }

        // Display result
        for (int i = 1; i <= 5; i++) {

            System.out.println(
                    "Rating " + i +
                            " = " + freq[i]);
        }
    }
}