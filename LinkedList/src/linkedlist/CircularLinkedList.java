package linkedlist;

public class CircularLinkedList<Type> {

    CircularNode<Type> head;

    // Creates an empty circular list
    public CircularLinkedList() {
        head = null;
    }

    // Inserts a new node at the end
    public void insert(Type data) {

        CircularNode<Type> newNode = new CircularNode<>(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            CircularNode<Type> curr = head;

            while (curr.next != head) {
                curr = curr.next;
            }

            curr.next = newNode;
            newNode.next = head;
        }
    }

    // Prints all nodes in the circular list
    public void print() {

        if (head == null) {
            System.out.println("Empty List");
            return;
        }

        CircularNode<Type> curr = head;

        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != head);

        System.out.println("(back to head)");
    }
}