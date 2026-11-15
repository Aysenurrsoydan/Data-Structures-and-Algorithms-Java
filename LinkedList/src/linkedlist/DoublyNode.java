package linkedlist;

public class DoublyNode<Type> {

    Type data;
    DoublyNode<Type> next;
    DoublyNode<Type> prev;

    // Creates a new doubly node
    public DoublyNode(Type data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}