package abstraction;

public interface Animal {
    void run();
    void eat();
    void sleep();

    default void dance(){
        System.out.println("dance");
    }
}
