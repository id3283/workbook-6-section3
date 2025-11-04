package interfaces.ex1;

import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Asset> assets = new ArrayList<>();

    public void addAsset(Asset asset) {
        this.assets.add(asset);
    }

    double getValue() {
        double value = 0;

        for (Asset a: assets) {
            value += a.getValue();
        }

        return value;
    }

}
