// Code with swaroop
// public class classObjects {

//     public static void main(String[] args) {
        
//         CSE student1 = new CSE();
//         student1.setName("GANA");
//         System.out.println(student1.name);
//     }
// }
// // class,object,methods,class variables
// class CSE { 
    
    
//     int rollNo;
//     String name;
//     int mobile;
    
//     public void setName(String n) {
//         this.name = n;
//     }
// }


// Apna college

public class classObjects {
    public static void main(String[] args) {
        Pen p1 = new Pen(); //created a pen object p1
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        // p1.setColor("Yellow");
        p1.color = "Yellow";
        System.out.println(p1.color);

        Student Gana = new Student();
        Gana.percentage = 99;
        System.out.println(Gana.percentage);
    }
}

// When ever you creating an class it should always be below the file class
class Pen {
    // Objects + methods/functions()
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

class Student {
    String name;
    int age;
    float percentage;//cgpa

    void calcPercentage(int chem, int phy, int math) {
        percentage = (chem + phy + math) / 3;
    }
}