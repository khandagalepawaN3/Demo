package abstraction;

public class Dog implements Animal {

    @Override
    public void run(){
        System.out.println("Dog runs");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats");
    }

    @Override
    public void sleep() {
        System.out.println("Dog sleeps");
    }

    @Override
    public void dance(){
//        ClientLC.main(new String[]{});
        System.out.println("Dog dance");
    };

}
