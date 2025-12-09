package keyword.runnable.multithreading;

public class Main {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new MyRunnable());
        Thread thread2= new Thread(new MyRunnable());
        thread1.start(); // creating first thread
        thread2.start(); // creating second thread
    }
}
