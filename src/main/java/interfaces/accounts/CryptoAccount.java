package interfaces.accounts;

public class CryptoAccount implements Account, TradingAccount {
    @Override
    public void deposit(double money) {
    }

    @Override
    public void withdrawl(double money) {
    }

    @Override
    public double checkBalance() {
        return 0;
    }

    @Override
    public void loseMoney(double netWorth) {

    }
}
