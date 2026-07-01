package ConstructorChaining;

public class B extends A{
    B(){
        super("MESSI");
        System.out.println("inside b");
    }

    B(Integer a, String name){
        super();
        System.out.println(name+" "+a);
    }
}