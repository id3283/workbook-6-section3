package streams;

public class Employee {
    public String firstName;
    public String lastName;

    public static int hoursPerWeek = 40;

    public Employee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
