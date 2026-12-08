package test;

import adt.LinkedQueue;

public class LinkedQueueTest {
    public static void main(String[] args) {
        LinkedQueue<String> queue = new LinkedQueue<>();
        System.out.println("Empty?: " + queue.isEmpty());// Expect true

        //Add 3 entries to queue
        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");

        System.out.println("Added 3 items to Queue");
        System.out.println("Check Size: " + queue.size());
        System.out.println("Front of Queue: " + queue.getFront());
        System.out.println("Removing 3 items from queue");
        System.out.println("Dequeue 1: " + queue.dequeue());
        System.out.println("Dequeue 2: " + queue.dequeue());
        System.out.println("Dequeue 3: " + queue.dequeue());
        try{
            queue.dequeue();
            System.out.println("Successfully dequeued");
        }catch(IllegalStateException e){
            System.out.println("Cannot remove as " + e.getMessage());
        }
        try{
            queue.getFront();
            System.out.println("Successfully displayed item at front of queue");
        }catch(IllegalStateException e){
            System.out.println("There is no value at the front of the queue as " + e.getMessage());
        }
        System.out.println("Testing Clear.....");

        // Adding new entries
        queue.enqueue("a");
        queue.enqueue("b");
        System.out.println("Is Empty Check: " + queue.isEmpty()); //Expected false
        System.out.println("Clearing>>>>>>>>>");
        // Clearing queue
        queue.clear();
        System.out.println("Is Empty Check: " + queue.isEmpty());

        queue.enqueue("X");
        System.out.println("Checking new Size after adding x: " + queue.size());
        System.out.println("Front Value: " + queue.getFront());

        System.out.println("Turn-order alternation test (expect a, b, a, b):");
        queue.clear();
        queue.enqueue("a");
        queue.enqueue("b");
        for (int round = 1; round <= 4; round++) {
            System.out.println("Round " + round + " first player: " + queue.getFront());
            String p = queue.dequeue();
            queue.enqueue(p);
        }



    }


}
