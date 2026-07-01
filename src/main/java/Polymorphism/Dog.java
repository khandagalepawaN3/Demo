package Polymorphism;

public class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog sounds");
    }

    void eat(){
        System.out.println("Dog eat");
    }

    int eat(int s){
       System.out.println(s);
       return s;
    }
}
