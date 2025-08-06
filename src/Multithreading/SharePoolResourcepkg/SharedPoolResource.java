package Multithreading.SharePoolResourcepkg;

public class SharedPoolResource {
    boolean itemAvailability = false;

    public synchronized void addItem(){
        itemAvailability = true;
        System.out.println("producer thread calling the notify method");
        notifyAll();
    }

    public synchronized  void consumeItem(){
        System.out.println("Consumer thread inside consumeItem method");
        if(!itemAvailability){
            try{
                System.out.println("Consumer thread is waiting");
                wait();// release all the monitor lock
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Consumer thread consumed the item");
        itemAvailability = false;
    }
}
