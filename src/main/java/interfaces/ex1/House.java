package interfaces.ex1;

public class House extends FixedAsset {
    int squareFeet;

    public House(String name, double marketValue) {
        super(name, marketValue);
    }
    public House(String name, double marketValue, int sqft) {
        super(name, marketValue);
        this.squareFeet = sqft;
    }

    //how
    @Override
    public double getValue() {
        return this.squareFeet * 200;
    }


}
