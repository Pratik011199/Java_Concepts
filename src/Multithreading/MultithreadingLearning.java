package Multithreading;

public class MultithreadingLearning implements Runnable{
    public void run(){
        System.out.println("code executed by Thread :"+Thread.currentThread().getName());
    }
//    public static void main(String[] args) {
//        System.out.println("Thread Name : "+Thread.currentThread().getName());
    //}
}
