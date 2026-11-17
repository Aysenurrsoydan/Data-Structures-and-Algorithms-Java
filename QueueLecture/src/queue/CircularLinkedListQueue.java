package queue;

public class CircularLinkedListQueue<Type> implements Queue<Type> {

    private Node<Type> tail;
    private int count;

    public CircularLinkedListQueue() {
        tail = null;
        count = 0;
    }

    
    public void enqueue(Type item) {

        Node<Type> node = new Node<>(item, null);

        if (isEmpty()) {

            node.next = node;

        } else {

            node.next = tail.next;
            tail.next = node;

        }

        tail = node;
        count++;

    }
    
    
    public Type dequeue() {

        if (isEmpty()) {
            return null;
        }

        Node<Type> first = tail.next;

        if (first == tail) {
            tail = null;
        } else {
            tail.next = first.next;
        }

        count--;

        return first.data;

    }
    
    
    public Type front() {

        if (isEmpty()) {
            return null;
        }

        return tail.next.data;

    }
    
    
    public boolean isEmpty() {
        return tail == null;
    }
    
    
    public int size() {
        return count;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}