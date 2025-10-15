// Parent class (common details)
class Patient {
    String name;
    int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void showDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// InPatient (extra feature: roomNumber)
class InPatient extends Patient {
    int roomNumber;

    InPatient(String name, int age, int roomNumber) {
        super(name, age);
        this.roomNumber = roomNumber;
    }

    void showInPatient() {
        showDetails();
        System.out.println("Room Number: " + roomNumber);
    }
}

// OutPatient (extra feature: appointmentDate)
class OutPatient extends Patient {
    String appointmentDate;

    OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }

    void showOutPatient() {
        showDetails();
        System.out.println("Appointment Date: " + appointmentDate);
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        InPatient p1 = new InPatient("Alice", 30, 101);
        OutPatient p2 = new OutPatient("Bob", 25, "10-Sep-2025");

        p1.showInPatient();
        System.out.println();
        p2.showOutPatient();
    }
}
