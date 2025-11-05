package interfaces.ex1;

abstract public class FixedAsset implements Valuable {
    String name;
    double marketValue;

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    public String getName() {
        return name;
    }

    abstract public double getValue();

    @Override
    public String toString() {
        return super.toString() + " value: " + this.getValue();
    }
}
