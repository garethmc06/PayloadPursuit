package adt;
// A single link in a chain: holds one item and a reference to the next node.
public class MyNode<T> {
    private T data;
    private MyNode<T> next;

    public MyNode(T dataValue) {
        this.next = null;
        this.data = dataValue;
    }

    public T getData() {
        return this.data;
    }

    public MyNode<T> getNext() {
        return next;
    }

    public void setData(T dataValue) {
        data = dataValue;
    }

    public void setNext(MyNode<T> nextNode) {
        next = nextNode;
    }


}
