// Inheritance  - Single Inheritance
class Animals {

    void eat() {
        System.out.println("Animal is Eating");
    }
}

class Dog extends Animals {

    void bark() {
        System.out.println("Dog is Barking");
    }
}

public class Animal {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();
        d.bark();
    }
}