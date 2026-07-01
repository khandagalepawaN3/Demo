package Polymorphism;

public class Client {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
            d.eat(10);

            Animal a = new Dog();
            a.sound();
    }
}
