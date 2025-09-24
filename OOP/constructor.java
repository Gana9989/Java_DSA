public class constructor {
    public static void main(String[] args) {
        // Student s1 = new Student("Gana");
        Student s1 = new Student();
        Student s2 = new Student("GanaSai");
        Student s3 = new Student(61);
        // Student s4 = new Student("Gana", 61); -> This will give you error becoz that type of constructor is not declared

        System.out.println(s2.name);
        System.out.println(s3.roll);
    }
}

class Student {
    String name;
    int roll;

    // Non - parametirized constructor
    Student() {
        System.out.println("Constructure is called...");
    }

    // parametirized constructor
    Student(String name) {
        this.name = name;
    }

    Student(int roll) {
        this.roll = roll;
    }
}
