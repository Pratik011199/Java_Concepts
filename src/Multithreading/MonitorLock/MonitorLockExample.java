package Multithreading.MonitorLock;

public class MonitorLockExample {
    public synchronized void task1(){
        try{
            System.out.println("inside task");
            Thread.sleep(10000);
            System.out.println("task 1 completed");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void task2(){
        System.out.println("task2,but  before synchronized");
        synchronized (this){
            System.out.println("task 2, inside synchronized");
        }
    }

    public void task3(){
        System.out.println("inside task 3 method");
    }
}
