package Multithreading;

public class MultithreadingLearningExtendingThread extends Thread{
    public void run(){
        System.out.println("code executed by Thread : " + Thread.currentThread().getName());
    }
}
