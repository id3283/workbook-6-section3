package interfaces.ex1;

public class Jewelry extends FixedAsset implements Valuable{
    double karat;

    public Jewelry(String name, double karat) {
        super(name, 0);
        this.karat = karat;
        this.marketValue = this.getValue();
    }

    @Override
    public double getValue() {
        return this.karat * 1000;
    }


}
