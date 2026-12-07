package adt;

public class ArrayStack<T> implements StackInterface<T> {
    private T[] stack;
    private int topIndex;

    public ArrayStack(int capacity){
        T[] temp = (T[]) new Object[capacity];
        stack = temp;
        topIndex = -1;
    }

    @Override
    public void push(T newEntry) {
        if(topIndex == stack.length-1){
            throw new IllegalStateException("Stack is full");
        }
        topIndex++;
        stack[topIndex] = newEntry;
    }

    @Override
    public T pop() {
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty");
        }
        T topEntry = stack[topIndex];
        stack[topIndex] = null;
        topIndex--;
        return topEntry;
    }

    @Override
    public T peek() {
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty");
        }
        return stack[topIndex];
    }

    @Override
    public boolean isEmpty() {
        return topIndex == -1;
    }

    @Override
    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }
    public int size() {
        return topIndex + 1;
    }
}

