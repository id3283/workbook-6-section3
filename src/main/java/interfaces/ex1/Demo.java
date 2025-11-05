package interfaces.ex1;

import java.util.ArrayList;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        ArrayList<Valuable> valuables = new ArrayList<>();

        Jewelry bracelet = new Jewelry("bracelet", 3);
        valuables.add(bracelet);

        House myPad = new House("dump", 88);
        valuables.add(myPad);




    }
}
