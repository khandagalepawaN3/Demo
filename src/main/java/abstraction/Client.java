package abstraction;


public class Client {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sleep();
        animal.run();
        animal.eat();
        animal.dance();

        User u = new Student();
        u.run();



    }
}
