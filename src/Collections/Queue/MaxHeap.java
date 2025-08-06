package Collections.Queue;

import java.util.PriorityQueue;

public class MaxHeap {
    public static void main(String[] args) {
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>((Integer a, Integer b) -> b-a);
        maxPQ.add(5);
        maxPQ.add(2);
        maxPQ.add(8);
        maxPQ.add(1);
        // lets print all the values
        maxPQ.forEach((Integer val) -> System.out.println(val));

        // remove top element from the PQ
        while(!maxPQ.isEmpty()) {
            int val = maxPQ.poll();
            System.out.println("remove from top" + val);
        }
    }
}
