package Multithreading.ProducerConsumer;

public class ProducerConsumerMain {
    public static void main(String[] args) {
        ShareResourceClass shareResourceClass = new ShareResourceClass(3);
        //creating producer thread using lambda expression
        Thread producerThread = new Thread(() -> {
            try{
                for(int i = 0; i<=6 ;i++){
                    shareResourceClass.produce(i);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        //creating producer thread using lambda expression
        Thread consumerThread = new Thread(() -> {
            try{
                for(int i = 0; i<=6 ;i++){
                    shareResourceClass.consume();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        producerThread.start();
        consumerThread.start();
    }
}
