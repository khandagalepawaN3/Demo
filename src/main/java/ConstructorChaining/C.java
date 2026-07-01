package ConstructorChaining;

public class C extends B{
    C(){
        super();
        System.out.println("inside c");
    }

    C(Integer a, String name){
        super();
        System.out.println(name+" "+a);

    }

}
