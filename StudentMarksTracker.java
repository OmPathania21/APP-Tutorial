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

public class StudentMarksTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Rahul", new int[]{85, 90, 95}),
            new Student("Priya", new int[]{88, 92, 91}),
            new Student("Karan", new int[]{80, 85, 87})
        };

        Student top = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > top.getAverage()) {
                top = students[i];
            }
        }

        System.out.println("Top Student: " + top.name);
        System.out.println("Average Marks: " + top.getAverage());
    }
}
