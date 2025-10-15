class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
}

public class EmployeeOOP {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Alice", 25000.0),
            new Employee("Bob", 55000.5),
            new Employee("Charlie", 47000.0),
            new Employee("David", 62000.75)
        };

        Employee highestPaid = employees[0];

        for (int i = 1; i < employees.length; i++) {
            if (employees[i].getSalary() > highestPaid.getSalary()) {
                highestPaid = employees[i];
            }
        }

        System.out.printf("Highest paid employee is %s with salary: %.2f\n", highestPaid.getName(), highestPaid.getSalary());
    }
}
