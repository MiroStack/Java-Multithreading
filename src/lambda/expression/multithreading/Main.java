package lambda.expression.multithreading;

public class Main {
    public static void main(String[] args) {
        Runnable task = ()->{
            for(int i = 0; i < 5; i++){
                System.out.println("Thread "+Thread.currentThread().threadId()+": "+i);
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        thread1.start();
        thread2.start();
        System.out.println("Using lambda expression.");

    }
}
