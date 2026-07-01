package oddEvenUsingThreads;

public class Client {
//    int[] arr= {1,2,3,4,5,6,7,1,3,4,5,6,7};

    /// /    OddEven oddEven =  new Odd();
//    Thread thread1 = new Thread(new Odd(arr));
//
//    Thread thread2 = new Thread(new Even(arr));
//
//
//    thread1.start();
//    thread2.start();
    static void main() {
        int[] numbers = {12, 5, 8, 21, 34, 7, 19, 42, 51};

        // Thread 1: Filters and prints even numbers
        Thread evenThread = new Thread(() -> {
            System.out.print("Even Numbers: ");
            for (int num : numbers) {
                if (num % 2 == 0) {
                    System.out.println(num + " ");
                }
            }
            System.out.println(); // New line for formatting
        });

        // Thread 2: Filters and prints odd numbers
        Thread oddThread = new Thread(() -> {
            System.out.print("Odd Numbers: ");
            for (int num : numbers) {
                if (num % 2 != 0) {
                    System.out.println(num + " ");
                }
            }
            System.out.println(); // New line for formatting
        });

        // Start both threads concurrently
        evenThread.start();
        oddThread.start();
    }
}