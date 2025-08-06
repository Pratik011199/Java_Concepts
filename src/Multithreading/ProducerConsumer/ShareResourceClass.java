package Multithreading.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class ShareResourceClass {
    private Queue<Integer> sharedBuffer;
    private int bufferSize;

    public ShareResourceClass(int bufferSize){
        sharedBuffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void produce(int item) throws Exception{
        //if buffer is full, wait for the consumer to consume items
        while(sharedBuffer.size() == bufferSize){
            System.out.println("Buffer is full, producer is waiting for consumer");
            wait();
        }
        sharedBuffer.add(item);
        System.out.println("Produced: " + item);
        //notify the consumer there are items to consume now
        notify();
    }

    public synchronized  int consume() throws Exception{
        //Buffer is empty, waiting for producer to produce
        while(sharedBuffer.isEmpty()){
            System.out.println("Buffer is empty, waiting for producer to produce");
            wait();
        }
        int item  = sharedBuffer.poll();
        System.out.println("Consumed: "+ item);
        //Notify the producer that there is empty space in the buffer
        notify();
        return item;
    }
}
