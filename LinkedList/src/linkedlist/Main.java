package linkedlist;

public class Main {

    public static void main(String[] args) {

        MyLinkedList<Integer> list = new MyLinkedList<>();

        // Insert numbers from 1 to 10
        Node<Integer> last = list.zeroth();

        for (int i = 1; i <= 10; i++) {
            list.insertAfter(i, last);
            last = last.next;
        }

        System.out.println("Original List:");
        list.print();

        // Insert 14 after 7
        list.insertAfter(14, list.find(7));

        // Insert 16 after 8
        list.insertAfter(16, list.find(8));

        System.out.println("After Insertions:");
        list.print();

        // Remove 3
        list.remove(3);

        // Try to remove 40
        list.remove(40);

        System.out.println("After Removals:");
        list.print();

        // Empty the list
        list.makeEmpty();

        System.out.println("After makeEmpty:");
        list.print();
    }
}