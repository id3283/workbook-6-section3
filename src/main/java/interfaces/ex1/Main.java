package interfaces.ex1;

public class Main {

    public static void main(String[] args) {
        FixedAsset house = new House("flat", 500_000, 200);
        Jewelry bracelet = new Jewelry("bracelet", 500);
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(100);

        Portfolio portfolio = new Portfolio();

        portfolio.addAsset(house);
        portfolio.addAsset(bracelet);
        portfolio.addAsset(bankAccount);

        System.out.println(portfolio.getValue());
    }
}
