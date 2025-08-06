package Multithreading;

public class Main {
    public static void main(String[] args) {
        System.out.println("Going inside Main method: " + Thread.currentThread().getName());
        //By implememnting Runnable Interface
        //MultithreadingLearning obj1 = new MultithreadingLearning();
       // Thread thread = new Thread(obj1);
        //thread.start();
        MultithreadingLearningExtendingThread obj2 = new MultithreadingLearningExtendingThread();
        obj2.start();
        System.out.println("Finish the main method: " + Thread.currentThread().getName());
    }
}
