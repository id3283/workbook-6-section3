package interfaces.ex1;

public interface Valuable extends Comparable<Valuable> {

    //what
    double getValue();

    @Override
    default int compareTo(Valuable that) {
        if(this.getValue() > that.getValue()) {
            return 1;
        }
        if(this.getValue() < that.getValue() ) {
            return -1;
        }
        return 0;
    }

}
