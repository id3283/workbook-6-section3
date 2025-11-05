package generics;

public class Box<T> {
    private T theValue;

    public Box() {
    }

    public T getTheValue() {
        return theValue;
    }

    public void setTheValue(T theValue) {
        this.theValue = theValue;
    }
}
