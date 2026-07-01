package HelloWorldThreads;

public class HelloWorld implements Runnable {
    @Override
    public void run() {
        System.out.print("Hello World"+" "+Thread.currentThread().getName());
    }
}
