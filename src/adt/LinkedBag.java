package adt;

// This is an implementation of a bag using a linked list. New items go at the front and adding them is O(1).
public class LinkedBag<T> implements BagInterface<T> {
    private MyNode<T> firstNode;
    private int numberOfEntries;

    public LinkedBag() {
        firstNode = null;
        numberOfEntries = 0;
    }

    @Override
    public int getCurrentSize(){
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty(){
        return firstNode == null;
    }

    @Override
    public boolean addNewEntry(T newEntry){
        MyNode<T> newNode = new MyNode<>(newEntry);
        newNode.setNext(firstNode);
        firstNode = newNode;
        numberOfEntries++;
        return true;
    }

    @Override
    public T remove(){
        if(isEmpty()){
            return null;
        }
        T result = firstNode.getData();
        firstNode = firstNode.getNext();
        numberOfEntries--;
        return result;
    }

    @Override
    public boolean remove(T anEntry){
        MyNode<T> currentNode = firstNode;
        for( int i = 0; i < numberOfEntries; i++ ){
            if(anEntry.equals(currentNode.getData())){
                currentNode.setData(firstNode.getData());
                remove();
                return true;
            }
            currentNode = currentNode.getNext();
        }
        return false;
    }

    @Override
    public void clear(){
        firstNode = null;
        numberOfEntries = 0;
    }

    @Override
    public int getFrequencyOf(T anEntry){
        MyNode<T> currentNode = firstNode;
        int frequency = 0;
        for(int i = 0; i<numberOfEntries; i++){
            if(anEntry.equals(currentNode.getData())){
                frequency++;
            }
            currentNode = currentNode.getNext();
        }
        return frequency;
    }

    @Override
    public boolean contains(T anEntry){
        MyNode<T> currentNode = firstNode;
        for(int i = 0; i<numberOfEntries; i++){
            if(anEntry.equals(currentNode.getData())){
                return true;
            }
            currentNode = currentNode.getNext();
        }
        return false;
    }

    @Override
    public T[] toArray(){
        T[] result = (T[]) new Object[numberOfEntries];
        int index = 0;
        MyNode<T> currentNode = firstNode;
        while (currentNode != null){
            result[index++] = currentNode.getData();
            currentNode = currentNode.getNext();
        }
        return result;
    }
}
