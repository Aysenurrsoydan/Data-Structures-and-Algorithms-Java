package linkedlist;

public class CircularNode<Type> {

    Type data;
    CircularNode<Type> next;

    // Creates a new circular node
    public CircularNode(Type data) {
        this.data = data;
        this.next = null;
    }
}