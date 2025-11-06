package interfaces.ex1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Portfolio {

    private ArrayList<Valuable> valuables = new ArrayList<Valuable>();

    public void addSomethingOfValue(Valuable valuable) {
        this.valuables.add(valuable);
    }

    double getValue() {
        double value = 0;

        for (Valuable a : valuables) {
            value += a.getValue();
        }
        return value;
    }


    Valuable getLeastValuable() {
        Collections.sort(valuables);

        int lastIndex = valuables.size() - 1;
        return valuables.get(lastIndex);
    }

    Valuable getMostValuable() {
        Valuable mostValueThing  = valuables.get(0);
        for (Valuable currentThing: valuables) {

            if (currentThing.getValue() > mostValueThing.getValue()) {
                mostValueThing = currentThing;
            }
        }
        return mostValueThing;
    }
}
