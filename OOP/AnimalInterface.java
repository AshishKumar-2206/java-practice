//Inheritance - Multilevel Inheritance
interface Animal2 {

    void sound();
}

class Cat implements Animal2 {

    public void sound() {
        System.out.println("Cat Says Meow");
    }
}

public class AnimalInterface {
    public static void main(String[] args) {

        Cat c = new Cat();

        c.sound();
    }
}