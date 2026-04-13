package week5workshop;
interface Animal {
    void eat();
    void walk();
}

interface Printable {
    void display();
}

class Cow implements Animal, Printable {
    public void eat() {
        System.out.println("Cow eats grass");
    }

    public void walk() {
        System.out.println("Cow walks on 4 legs");
    }

    public void display() {
        System.out.println("This is a cow");
    }
}

interface LivingBeing {
    void specialFeature();
}

class Fish implements LivingBeing {
    public void specialFeature() {
        System.out.println("Fish can swim");
    }
}

class Bird implements LivingBeing {
    public void specialFeature() {
        System.out.println("Birds can fly");
    }
}

public class TestInterfaces {
    public static void main(String[] args) {
        Cow c = new Cow();
        c.eat();
        c.walk();
        c.display();

        Fish f = new Fish();
        Bird b = new Bird();

        f.specialFeature();
        b.specialFeature();
    }
}