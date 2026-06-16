package ATM_Simulation;
public class Main {

    public static void main(String[] args) {

        BankAccount acc = new BankAccount(5000);

        acc.withdraw(1000);

        System.out.println(
                "Balance = " + acc.getBalance());
    }
}