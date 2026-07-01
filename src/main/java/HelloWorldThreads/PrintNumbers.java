package HelloWorldThreads;

public class PrintNumbers implements Runnable{
    int number;


    public PrintNumbers(int number){
        this.number = number;
    }

    @Override
    public void run(){
        System.out.println(number+" inside thread "+Thread.currentThread().getName());
    }
}
