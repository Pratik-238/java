// Implement a Java program to demonstrate multithreading using the Runnable interface for printing numbers 1 to 10 using two threads. 

class NumberPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
        }
    }
}

public class practical07 {
    public static void main(String[] args) {
        Runnable task = new NumberPrinter();
        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        t1.start();
        t2.start();
    }
}
