class Employee {
    int id;
    String name;
    int[] salaries;

    Employee(int id, String name, int[] salaries) {
        this.id = id;
        this.name = name;
        this.salaries = salaries;
    }

    int totalSalary() {
        int sum = 0;
        for (int s : salaries) sum += s;
        return sum;
    }
}

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee(101, "Rahul", new int[]{30000, 32000, 31000, 33000, 34000, 35000}),
            new Employee(102, "Priya", new int[]{40000, 42000, 41000, 43000, 44000, 45000}),
            new Employee(103, "Karan", new int[]{28000, 29000, 30000, 31000, 32000, 33000})
        };

        Employee top = employees[0];
        for (int i = 1; i < employees.length; i++) {
            if (employees[i].totalSalary() > top.totalSalary()) {
                top = employees[i];
            }
        }

        System.out.println("Highest Earner: " + top.name);
        System.out.println("Total Salary (6 months): " + top.totalSalary());
    }
}
