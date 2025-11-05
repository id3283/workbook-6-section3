package generics;

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person();
        Person p2 = new Person();
        System.out.println(add(1, 2));
    }


    public static <T> void displayWithLabel(String label, T value) {
        System.out.println(label + ": " + value.toString());
    }

    public static <T extends Number> double add(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
}
