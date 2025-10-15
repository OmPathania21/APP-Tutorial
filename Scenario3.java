class Employee {
    double calculateSalary() {
        return 0.0;
    }
}

class Manager extends Employee {
    double baseSalary = 50000;
    double bonus = 15000;

    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    double baseSalary = 40000;
    double overtimePay = 10000;

    @Override
    double calculateSalary() {
        return baseSalary + overtimePay;
    }
}

public class Scenario3 {
    public static void main(String[] args) {
        Employee e1 = new Manager();
        Employee e2 = new Developer();

        System.out.println("Manager Salary: " + e1.calculateSalary());
        System.out.println("Developer Salary: " + e2.calculateSalary());
    }
}
