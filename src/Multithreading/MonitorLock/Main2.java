package Multithreading.MonitorLock;

public class Main2 {
    public static void main(String[] args) {
        MonitorLockExample obj3 = new MonitorLockExample();
        Thread t1 = new Thread(()-> {obj3.task1();});
        Thread t2 = new Thread(()-> {obj3.task2();});
        Thread t3 = new Thread(()-> {obj3.task3();});

        t1.start();
        t2.start();
        t3.start();
    }
}
