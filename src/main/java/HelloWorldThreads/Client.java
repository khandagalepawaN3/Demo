package HelloWorldThreads;

public class Client {
    static void main() {
//        HelloWorld helloWorld = new HelloWorld();
//        Thread thread = new Thread(helloWorld);
//        thread.start();

        Thread thread1 = new Thread();
        Thread thread2 = new Thread();

        for(int i=0;i<=100;i++){
            Thread thread = new Thread(new PrintNumbers(i),"Thread"+i);
            thread.start();
        }
    }
}
