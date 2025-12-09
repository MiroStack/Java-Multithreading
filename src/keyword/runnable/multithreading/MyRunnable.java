package keyword.runnable.multithreading;

public class MyRunnable implements Runnable{
    public void run(){
        //Code tobe executed in the new thread
        for(int i = 0; i < 5; i++){
            System.out.println("Thread "+ Thread.currentThread().threadId()+": "+i);
        }
    }
}
