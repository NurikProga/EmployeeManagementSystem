public class Employee {
    private int id;
    private static int idGenerator = 1;
    private String firstName;
    private String lastName;
    private double salary;

    public Employee() {
        id = idGenerator++;
    }

    public Employee(String firstName, String lastName, double salary) {
        id = idGenerator++;
        setFirstName(firstName);
        setLastName(lastName);
        setSalary(salary);
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + firstName + " " + lastName + " " + salary;
    }
}
