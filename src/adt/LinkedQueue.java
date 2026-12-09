package adt;


// First in First Out, a linked chain with front and rear pointers.
// Both operations are O(1)
public class LinkedQueue<T> implements QueueInterface<T> {
    private MyNode<T> front;
    private MyNode<T> rear;
    private int size;

    public LinkedQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    @Override
    public void enqueue(T newEntry) {
        MyNode<T> newNode = new MyNode<>(newEntry);
        if(isEmpty()){
            front = newNode;
            rear = newNode;
        }else{
            rear.setNext(newNode);
            rear = newNode;
        }
        size++;
    }

    @Override
    public T dequeue() {

        if(isEmpty()){
            throw new IllegalStateException("Queue is Empty!");
        }
        MyNode<T> temp = front;
        front = front.getNext();
        size--;
        if(front == null){
            rear = null;
        }

        return temp.getData();
    }

    @Override
    public T getFront() {
        if(isEmpty()){
            throw new IllegalStateException("The Queue is empty!");
        }
        return front.getData();
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public int size(){
        return size;
    }


    //Returns the entries front to end without removing them
    public Object[] toArray(){
        Object[] result = new Object[size];
        int index = 0;
        MyNode<T> currentNode = front;

        while(currentNode != null){
            result[index++] = currentNode.getData();
            currentNode = currentNode.getNext();

        }
        return result;

    }

}
