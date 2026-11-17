package queue;

public class LinkedListQueue<Type> implements Queue<Type> {

    private Node<Type> head;
    private Node<Type> tail;
    private int count;

    public LinkedListQueue() {
        head = null;
        tail = null;
        count = 0;
    }
    
    
    public void enqueue(Type item) {

        Node<Type> node = new Node<>(item, null);

        if (isEmpty()) {

            head = node;
            tail = node;

        } else {

            tail.next = node;
            tail = node;

        }

        count++;
    }
    
    
    public Type dequeue() {

        if (isEmpty()) {
            return null;
        }

        Type retVal = head.data;

        head = head.next;

        if (head == null) {
            tail = null;
        }

        count--;

        return retVal;
    }
    
    
    public Type front() {

        if (isEmpty()) {
            return null;
        }

        return head.data;
    }
    
    
    public boolean isEmpty() {
        return head == null;
    }
    
    
    public int size() {
        return count;
    }
    
    
    
    
    
    
    
    
    
    
    
    

}
