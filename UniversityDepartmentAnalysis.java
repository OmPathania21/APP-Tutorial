class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double getAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }
}

class Department {
    String departmentName;
    Student[] students;

    Department(String departmentName, Student[] students) {
        this.departmentName = departmentName;
        this.students = students;
    }

    double getDepartmentAverage() {
        double total = 0;
        for (Student s : students) total += s.getAverage();
        return total / students.length;
    }
}

public class UniversityDepartmentAnalysis {
    public static void main(String[] args) {
        Department[] departments = {
            new Department("Computer Science", new Student[]{
                new Student("Rahul", new int[]{80, 85, 90}),
                new Student("Priya", new int[]{75, 88, 92})
            }),
            new Department("Electronics", new Student[]{
                new Student("Karan", new int[]{70, 72, 68}),
                new Student("Meena", new int[]{74, 76, 80})
            }),
            new Department("Mechanical", new Student[]{
                new Student("Amit", new int[]{90, 85, 95}),
                new Student("Sneha", new int[]{88, 92, 91})
            })
        };

        Department best = departments[0];
        for (int i = 1; i < departments.length; i++) {
            if (departments[i].getDepartmentAverage() > best.getDepartmentAverage()) {
                best = departments[i];
            }
        }

        System.out.println("Best Department: " + best.departmentName);
        System.out.println("Average Marks per Student: " + best.getDepartmentAverage());
    }
}
