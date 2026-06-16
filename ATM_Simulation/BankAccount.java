package ATM_Simulation;
class BankAccount {

    // Hidden balance
    private double balance;

    BankAccount(double balance) {

        this.balance = balance;
    }

    // Withdraw money
    public void withdraw(double amt) {

        if (amt > 0 &&
                amt <= balance) {

            balance -= amt;

            System.out.println(
                    "Withdraw successful");
        }

        else {

            System.out.println(
                    "Invalid amount");
        }
    }

    public double getBalance() {

        return balance;
    }
}
