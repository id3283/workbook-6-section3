package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {



        // Use the List interface as the type of employees
        // so that we can work with some of the generic methods
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("David", "Dykes"));
        employees.add(new Employee("Helena", "Kim"));

        Employee magicMike = new Employee("Michael", "Elliston");

        System.out.println(magicMike.lastName);
        System.out.println(Employee.hoursPerWeek);

        System.out.println(Employee.hoursPerWeek);

        int count = 0;
        String s = "";
        for (int i = 0; i < 5; i++) {
            count += 1;
        }
//
//        employees.add(magicMike);
//
//        int i = 42;
//        String name = " Bob ";
//        name.toLowerCase().trim();
//
//        String lastName = "Dykes";
//
//        List<Employee> matchingEmps = employees.stream()
//                .filter(  (p) -> p.getLastName().equals(lastName)  )
//                .toList();
//
//        employees.forEach(p -> {System.out.println(p.lastName);});
    }

    public void printEmployee(Employee p) {
        System.out.println();
    }

}
