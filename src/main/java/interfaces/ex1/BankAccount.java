package interfaces.ex1;

public class BankAccount implements Valuable{
    private String name;
    private double balance = 0;


    public BankAccount(String name) {
        this.name = name;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }


    @Override
    public double getValue() {
        return 0;
    }

    @Override
    public String toString() {
        return name + "balance: " + this.balance;
    }
}
