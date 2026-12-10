package adt;

// Interface for a Stack linked chain ADT
public interface StackInterface<T> {
    void push(T newEntry);
    //Adds a new entry to the top of the stack
    T pop();
    //Removes and returns the top entry from the stack
    T peek();
    //Returns the top entry from the stack without removing it
    boolean isEmpty();
    //Returns true if the stack is empty, false otherwise
    void clear();
    //Removes all entries from the stack
    int size();
    //Returns the number of entries in the stack
}
