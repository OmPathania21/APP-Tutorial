// Employee class with name, id, and salary
class Employee {
    String name;
    int id;
    double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name       : " + name);
        System.out.println("Salary     : " + salary);
        System.out.println("--------------------------");
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        
        Employee emp1 = new Employee("Alice", 101, 50000.0);
        Employee emp2 = new Employee("Bob", 102, 60000.0);

        System.out.println("Employee Details:");
        emp1.displayDetails();
        emp2.displayDetails();
    }
}