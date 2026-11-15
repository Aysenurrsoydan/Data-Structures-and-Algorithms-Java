package linkedlist;

public class MyLinkedList<Type> {

    public Node<Type> head;

    // Constructor: Creates an empty list with a dummy head
    public MyLinkedList() {
        head = new Node<>(null, null);
    }

    // Inserts a new node after the given node
    public void insertAfter(Type data, Node<Type> node) {
        Node<Type> newNode = new Node<>(data, node.next);
        node.next = newNode;
    }

    // Returns the dummy head node
    public Node<Type> zeroth() {
        return head;
    }

    // Returns the first actual node
    public Node<Type> first() {
        return head.next;
    }

    // Checks whether the list is empty
    public boolean isEmpty() {
        return first() == null;
    }

    // Searches for a node containing the given data
    public Node<Type> find(Type data) {
        Node<Type> curr = first();

        while (curr != null) {
            if (curr.data.equals(data)) {
                return curr;
            }

            curr = curr.next;
        }

        return null;
    }

    // Finds the node before the given data
    public Node<Type> findPrevious(Type data) {
        Node<Type> curr = zeroth();

        while (curr.next != null) {
            if (curr.next.data.equals(data)) {
                return curr;
            }

            curr = curr.next;
        }

        return null;
    }

    // Removes the node containing the given data
    public void remove(Type data) {
        Node<Type> n = findPrevious(data);

        if (n != null) {
            n.next = n.next.next;
        }
    }

    // Prints all nodes in the list
    public void print() {
        Node<Type> curr = first();

        System.out.print("-->");

        while (curr != null) {
            System.out.print(curr.data.toString() + "-->");
            curr = curr.next;
        }

        System.out.println("null");
    }

    // Removes all elements from the list
    public void makeEmpty() {
        head = new Node<>(null, null);
    }
}