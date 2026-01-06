// Write a Java program that creates two threads. The first thread should print numbers from 1 to 10 with a delay of 500 milliseconds between each number. The second thread should print the letters from 'A' to 'J' with a delay of 700 milliseconds between each letter. Use the Thread class to create the threads. 

class Numbers extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Letters extends Thread {
    public void run() {
        try {
            for (char c = 'A'; c <= 'J'; c++) {
                System.out.println("Letter: " + c);
                Thread.sleep(700);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class practical08 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Thread t1 = new Numbers();
        Thread t2 = new Letters();
        t1.start();
        t2.start();
    }
}
