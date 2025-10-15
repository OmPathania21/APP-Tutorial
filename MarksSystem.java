// Student class with encapsulation
class Student {
    private String name;
    private int marks; // private field (hidden)

    // Constructor
    Student(String name) {
        this.name = name;
    }

    // Getter → student can view marks
    public int getMarks() {
        return marks;
    }

    // Setter → only teacher should update marks
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) { // validation
            this.marks = marks;
        } else {
            System.out.println("Invalid marks for " + name);
        }
    }

    public String getName() {
        return name;
    }
}

// Teacher class that can update student marks
class Teacher {
    private String teacherName;

    Teacher(String teacherName) {
        this.teacherName = teacherName;
    }

    // Teacher updates marks
    public void updateMarks(Student student, int marks) {
        System.out.println(teacherName + " is updating " + student.getName() + "'s marks...");
        student.setMarks(marks);
    }
}

public class MarksSystem {
    public static void main(String[] args) {
        // Create students
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");

        // Create teacher
        Teacher t1 = new Teacher("Mr. Sharma");

        // Teacher updates marks
        t1.updateMarks(s1, 88);
        t1.updateMarks(s2, 95);

        // Students can only view marks
        System.out.println(s1.getName() + " can see marks: " + s1.getMarks());
        System.out.println(s2.getName() + " can see marks: " + s2.getMarks());
    }
}
