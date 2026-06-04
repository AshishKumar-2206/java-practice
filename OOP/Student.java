// Class and Object Creation in Java
class Students {

    int id = 176;
    String name = "Ashish Kumar Sahoo";

    void display() {
        System.out.println(id);
        System.out.println(name);
    }
}

public class Student {
    public static void main(String[] args) {

        Students s1 = new Students();

        s1.display();
    }
}