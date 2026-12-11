package lab19_21;

public class BankAccount {
    private double balance = 10000.0;

    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.printf("[%s] Deposited: %.2f | Balance: %.2f%n",
                Thread.currentThread().getName(), amount, balance);
    }

    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.printf("[%s] Withdrew : %.2f | Balance: %.2f%n",
                    Thread.currentThread().getName(), amount, balance);
        } else {
            System.out.printf("[%s] Insufficient funds for %.2f%n",
                    Thread.currentThread().getName(), amount);
        }
    }
}