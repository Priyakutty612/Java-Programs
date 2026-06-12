package local1;
class Animal {

    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Barking...");
    }
}

public class Inheritance {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();   // parent method
        d.bark();  // child method
    }
}

