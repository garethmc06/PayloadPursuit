package adt;

// Interface for a queue linked chain ADT
public interface QueueInterface<T> {

    // Adds an entry to the back of the queue.
    public void enqueue(T newEntry);

    // Removes the entry at the front of the queue and returns it
    public T dequeue();

    // Returns the entry at the front of the queue without removing it
    public T getFront();

    // Returns true if the queue is empty, false if not
    public boolean isEmpty();

    //Removes all entries within the queue
    public void clear();
}
