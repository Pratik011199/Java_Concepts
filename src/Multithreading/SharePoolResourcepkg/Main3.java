package Multithreading.SharePoolResourcepkg;

public class Main3 {
    public static void main(String[] args) {
        SharedPoolResource obj4 = new SharedPoolResource();
        Thread producerthread = new Thread(() -> {
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            obj4.addItem();
        });
        Thread consumerthread = new Thread(() -> {
            obj4.consumeItem();
        });

        producerthread.start();
        consumerthread.start();
    }
}
