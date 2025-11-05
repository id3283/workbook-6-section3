package interfaces.ex1;

public class Sailboat implements Valuable{
    double whatYouPaidForIt;

    public Sailboat(double whatYouPaidForIt) {
        this.whatYouPaidForIt = whatYouPaidForIt;
    }

    @Override
    public double getValue() {

        return whatYouPaidForIt / 2;
    }

    @Override
    public String toString() {
        return super.toString() + " Value: " + this.getValue();
    }
}
