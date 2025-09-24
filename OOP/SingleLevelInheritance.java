public class SingleLevelInheritance {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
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

// derived class
class Fish extends Animal { //extends keyword is used to extend all the data from base class to derived class
    int fins;

    void swim() {
        System.out.println("swims in water");
    }
}