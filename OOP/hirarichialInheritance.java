public class hirarichialInheritance {
    public static void main(String[] args) {
        Mammal human = new Mammal();
        human.color = "black";
        System.out.println(human.color);
        human.eat();
        human.walk();
        Birds parrot = new Birds();
        parrot.Fly();
        Fish dolphin = new Fish();
        dolphin.swim();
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
    void walk() {
        System.out.println("walks");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("swims");
    }
}

class Birds extends Animal {
    void Fly() {
        System.out.println("Flies");
    }
}