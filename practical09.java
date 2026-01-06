// Create a Java program that uses multiple threads to increment a shared counter. Implement a class Counter with a synchronized method increment() that increases the counter by 1. Create three threads that each increment the counter 1000 times. 
// After all threads finish, print the final value of the counter to ensure it is correct.  

class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterThread extends Thread {
    private Counter count;

    public CounterThread(Counter counter) {
        this.count = counter;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            count.increment();
        }
    }
}

public class practical09 {
    public static void main(String[] args) {
        Counter counter = new Counter();
        Thread t1 = new CounterThread(counter);
        Thread t2 = new CounterThread(counter);
        Thread t3 = new CounterThread(counter);
        t1.start();
        t2.start();
        t3.start();
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Final Counter Value: " + counter.getCount());
    }
}
