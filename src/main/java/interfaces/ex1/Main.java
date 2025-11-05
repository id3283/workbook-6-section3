package interfaces.ex1;

import java.util.Collections;

public class Main {

    public static void main(String[] args) {


        Jewelry ring = new Jewelry("diamond ring", 5);

        BankAccount checkingAccount = new BankAccount("Checking Account");
        checkingAccount.deposit(1_000_000);

        Sailboat boat = new Sailboat(1000);

        Portfolio portfolio = new Portfolio();
        portfolio.addSomethingOfValue(ring);
        portfolio.addSomethingOfValue(checkingAccount);
        portfolio.addSomethingOfValue(boat);

        Valuable mostValuableThing = portfolio.getMostValuable();
        System.out.println(mostValuableThing);

        Valuable leastValuableThing = portfolio.getLeastValuable();
        System.out.println(mostValuableThing);
    }
}
