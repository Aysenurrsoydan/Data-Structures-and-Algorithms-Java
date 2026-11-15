package linkedlist;

public class CircularDoublyLinkedList<Type> {

    DoublyNode<Type> head;

    // Creates a dummy head node
    public CircularDoublyLinkedList() {
        head = new DoublyNode<>(null);
        head.next = head;
        head.prev = head;
    }

    // Inserts a new node after the given node
    public void insertAfter(Type data, DoublyNode<Type> node) {

        DoublyNode<Type> newNode = new DoublyNode<>(data);

        newNode.next = node.next;
        newNode.prev = node;

        node.next.prev = newNode;
        node.next = newNode;
    }

    // Prints all nodes in the circular doubly linked list
    public void print() {

        DoublyNode<Type> curr = head.next;

        while (curr != head) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }

        System.out.println("(back to head)");
    }
}