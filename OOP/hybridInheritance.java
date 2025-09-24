public class hybridInheritance {
    public static void main(String[] args) {
        Human gana = new Human();
        gana.eat();
        gana.walk();
        gana.color = "black";
        System.out.println(gana.color);
    }
}

class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breaths");
    }

}

class Fish extends Animal {
    void swim() {
        System.out.println("swims");
    }
}

class Tuna extends Fish {
    
}

class Bird extends Animal {
    void fly() {
        System.out.println("flies");
    }
}

class Peacock extends Bird {

}

class Mammal extends Animal {
    void walk() {
        System.out.println("walks");
    }
}

class Human extends Mammal {

}