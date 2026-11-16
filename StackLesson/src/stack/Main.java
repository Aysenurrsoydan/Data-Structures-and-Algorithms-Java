package stack;

public class Main {

    public static void main(String[] args) {

        LinkedListStack<Integer> stack = new LinkedListStack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.top());

        System.out.println("Removed: " + stack.pop());

        System.out.println("New top: " + stack.top());

        System.out.println("Is empty: " + stack.isEmpty());

    }
}