public class MultiLevelInheritance {
    public static void main(String[] args) {
        Dog dobby = new Dog();
        dobby.eat();
        dobby.legs = 4;
        System.out.println(dobby.legs);
    }
}

// Base class
class Animal {
    String color; //property

    void eat() { //method
        System.out.println("eats");
    }

    void breathe() { //method
        System.out.println("breaths");
    }
}

class Mammal extends Animal {
    int legs;
}

class Dog extends Mammal {
    String breed;
}
