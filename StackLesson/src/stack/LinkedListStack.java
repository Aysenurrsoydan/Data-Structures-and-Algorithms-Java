package stack;

public class LinkedListStack<T> implements Stack<T> {

    private Node<T> top;

    private static class Node<T> {

        T data;
        Node<T> next;

        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    public LinkedListStack() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(T item) {

        Node<T> newNode = new Node<>(item, top);

        top = newNode;
    }

    public T pop() {

        if (isEmpty()) {
            return null;
        }

        T returnValue = top.data;

        top = top.next;

        return returnValue;
    }

    public T top() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }
}