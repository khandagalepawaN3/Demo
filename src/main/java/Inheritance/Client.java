package Inheritance;

public class Client {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.run();
        a.eat();
        Dog d = new Dog();
        d.bark();
        Animal b = new Cat();

        b.run();
        b.eat();

//        @Override
//        b.sound();

        Cat c = new Cat();
        c.sound();
    }
}
