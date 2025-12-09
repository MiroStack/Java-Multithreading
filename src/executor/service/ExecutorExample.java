package executor.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        //Create a thread pool with 2 threads
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for (int i = 0; i < 5; i++) {
            executor.submit(()->{
                System.out.println("Thread "+ Thread.currentThread().threadId()+" is running");
            });
        }
        executor.shutdown();
    }
}
