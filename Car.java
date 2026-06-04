// Class and Object Creation in Java - 2
class CarModel {

    String brand = "BMW";

    void start() {
        System.out.println("Car Started");
    }
}

public class Car {
    public static void main(String[] args) {

        CarModel c1 = new CarModel();

        System.out.println(c1.brand);

        c1.start();
    }
}