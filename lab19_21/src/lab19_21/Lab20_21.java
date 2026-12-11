package lab19_21;

public class Lab20_21 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread depositThread = new Thread(() -> {
            account.deposit(4000);
            account.deposit(2500);
        }, "Salary-Deposit");

        Thread withdrawThread = new Thread(() -> {
            account.withdraw(5000);
            account.withdraw(3000);
        }, "ATM-Withdraw");

        depositThread.start();
        withdrawThread.start();

        depositThread.join();
        withdrawThread.join();
    }
}