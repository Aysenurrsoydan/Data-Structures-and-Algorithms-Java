package stack;

import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        // 1. LINKED LIST STACK TESTİ
        System.out.println("=== LINKED LIST STACK ===");

        LinkedListStack<Integer> linkedStack = new LinkedListStack<>();

        linkedStack.push(10);
        linkedStack.push(20);
        linkedStack.push(30);

        System.out.println("Top: " + linkedStack.top());
        System.out.println("Pop: " + linkedStack.pop());
        System.out.println("New Top: " + linkedStack.top());


        // 2. ARRAY STACK TESTİ
        System.out.println("\n=== ARRAY STACK ===");

        ArrayStack<Integer> arrayStack = new ArrayStack<>();

        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);

        System.out.println("Top: " + arrayStack.top());
        System.out.println("Pop: " + arrayStack.pop());
        System.out.println("New Top: " + arrayStack.top());
        
        
     // 3. LIST STACK TESTİ
        System.out.println("\n=== LIST STACK ===");

        ListStack<Integer> listStack =
                new ListStack<>(new LinkedList<>());

        listStack.push(10);
        listStack.push(20);
        listStack.push(30);

        System.out.println("Top: " + listStack.top());
        System.out.println("Pop: " + listStack.pop());
        System.out.println("New Top: " + listStack.top());
        System.out.println("Is Empty: " + listStack.isEmpty());

    }
    
}