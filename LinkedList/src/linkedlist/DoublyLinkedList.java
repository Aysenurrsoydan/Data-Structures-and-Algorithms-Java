package linkedlist;

public class DoublyLinkedList<Type> {

    DoublyNode<Type> head;

    // Creates an empty doubly linked list
    public DoublyLinkedList() {
        head = null;
    }

    // Inserts a new node at the beginning
    public void insertFirst(Type data) {

        DoublyNode<Type> newNode = new DoublyNode<>(data);

        if (head != null) {
            head.prev = newNode;
            newNode.next = head;
        }

        head = newNode;
    }

    // Prints the list from beginning to end
    public void printForward() {

        DoublyNode<Type> curr = head;

        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }

        System.out.println("null");
    }

    // Prints the list from end to beginning
    public void printBackward() {

        DoublyNode<Type> curr = head;

        if (curr == null) {
            return;
        }

        while (curr.next != null) {
            curr = curr.next;
        }

        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }

        System.out.println("null");
    }
}