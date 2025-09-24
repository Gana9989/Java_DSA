import java.util.Arrays;

public class ShallowAndDeepConstructor {
    public static void main(String[] args) {
        // Create original Student
        Student s1 = new Student();
        s1.name = "GanaSai";
        s1.roll = 61;
        s1.password = "gana9989";

        s1.marks[0] = 100;
        s1.marks[1] = 98;
        s1.marks[2] = 97;

        s1.address = s1.new Address();
        s1.address.city = "Hyderabad";
        s1.address.state = "Telangana";
        s1.address.country = "India";

        System.out.println("Original Student (s1): " + s1);

        // Create a copy using the copy constructor
        Student s2 = new Student(s1);
        System.out.println("Copied Student (s2):   " + s2);

        // Modify s1 to see if s2 changes (to test deep vs shallow copy)
        s1.marks[0] = 50;             // should affect s2 if shallow copy
        s1.address.city = "Mumbai";   // should NOT affect s2 if deep copy

        System.out.println("\nAfter modifying s1:");
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
    }
}

class Student {
    String name;
    int roll;
    String password;
    int[] marks;
    Address address;

    class Address {
        String city;
        String state;
        String country;

        public String toString() {
            return city + ", " + state + ", " + country;
        }
    }

    // Copy constructor with deep copy for marks[] and address
    Student(Student other) {
        if (other == null) return;

        this.name = other.name;
        this.roll = other.roll;
        this.password = other.password;

        // Deep copy of marks array
        if (other.marks != null) {
            this.marks = Arrays.copyOf(other.marks, other.marks.length);
        }

        // Deep copy of address
        if (other.address != null) {
            this.address = new Address();
            this.address.city = other.address.city;
            this.address.state = other.address.state;
            this.address.country = other.address.country;
        }
    }

    Student() {
        marks = new int[3];
        System.out.println("Constructor is called...");
    }

    Student(String name) {
        this();
        this.name = name;
    }

    Student(int roll) {
        this();
        this.roll = roll;
    }

    public String toString() {
        return "Student{name='" + name + "', roll=" + roll +
                ", marks=" + Arrays.toString(marks) +
                ", address=" + (address != null ? address : "null") + "}";
    }
}
