package interfaces.ex1;

public class LiquidAsset extends Asset{
    String name;
    private double balance = 0;

    void deposit(double amount) {
        this.balance += amount;
    }

    void withdrawl(double amount) {
        this.balance -= amount;
    }

    double getValue() {
        return this.balance;
    }
}
