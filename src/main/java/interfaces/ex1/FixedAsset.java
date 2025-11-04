package interfaces.ex1;

public class FixedAsset extends Asset{
    String name;
    double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return this.marketValue;
    }
}
