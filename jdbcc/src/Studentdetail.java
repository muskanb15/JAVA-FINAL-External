class Person {
     public void display() {
        System.out.println("My name is Muskan");
    }
}

class Student extends Person {
    @Override
    public void display() {
        System.out.println("I am 18 years old");
    }
}

class City extends Person {
    @Override
    public void display() {
        System.out.println("I study in Chandigarh University");
    }
}

public class Studentdetail {
    public static void main(String[] args) {

        Person p;

        p = new Student();
        p.display();

        p = new City();
        p.display();
    }
}

