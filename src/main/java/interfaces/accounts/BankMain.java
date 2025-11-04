package interfaces.accounts;

public class BankMain {


    public void openAccount(Account accountToOpen) {
        accountToOpen.deposit(100);

    }

    public void crash(TradingAccount account) {
        System.out.println("Sorry, zero balance now.");
    }
}


