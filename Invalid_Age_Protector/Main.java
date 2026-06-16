package Invalid_Age_Protector;
public class Main {

    // Check voting eligibility
    static void checkEligibility(int age)
            throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException(
                    "Not eligible to vote");
        }

        System.out.println("Eligible to vote");
    }

    public static void main(String[] args) {

        try {

            // Check age
            checkEligibility(16);

        } catch (InvalidAgeException e) {

            // Display error message
            System.out.println(e.getMessage());
        }
    }
}