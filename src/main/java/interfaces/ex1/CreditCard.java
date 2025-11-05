package interfaces.ex1;

public class CreditCard implements Valuable{
    String name;
    String accountNumber;
    double balance;


    public CreditCard(String name, String accountNumber, double balance){
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void charge(double amount){
        this.balance = this.balance + amount;
    }

    public void pay(double amount){
        balance = balance - amount;
    }

    @Override
    public double getValue(){
        return balance * -1;
    }
}