public class copyConstructor {
    
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "GanaSai";
        s1.roll = 61;
        s1.password = "gana9989";

        s1.marks[0] = 100;
        s1.marks[1] = 98;
        s1.marks[2] = 97;


        Student s2 = new Student(s1); //copy
        s2.password = "gana45";
        s1.marks[2] = 100;

        for (int i = 0; i < 3; i++) {
            System.out.print(s2.marks[i] + " ");
        }

    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

    class Adress {
        String city;
    }
    // Copy constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks = s1.marks;
    }

    Student() {
        marks = new int[3];
        System.out.println("Constructure is called...");
    }

    Student(String name) {
        marks = new int[3];
        this.name = name;
    }

    Student(int roll) {
        marks = new int[3];
        this.roll = roll;
    }
}


