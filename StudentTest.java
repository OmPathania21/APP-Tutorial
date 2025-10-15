class Student {

    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

public class StudentTest {  
    public static void main(String[] args) {

        Student s1 = new Student(101, "Aarav Sharma", 88.5);
        Student s2 = new Student(102, "Priya Mehta", 92.0);

        s1.display();
        s2.display();
    }
}
