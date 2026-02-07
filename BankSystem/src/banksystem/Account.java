package banksystem;
public class Account {
    private double balance;

    public Account(double initbalance) {
        this.balance = initbalance;
    }
    public double getbalance() {

        return balance;

    }

    public boolean deposit(double amount) {

        balance += amount;

        return true;

    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }
}
