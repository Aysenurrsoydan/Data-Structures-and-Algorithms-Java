package stack;

public class ArrayStack<T> implements Stack<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] items;

    private int top;
    
    public ArrayStack() {

        items = new Object[DEFAULT_CAPACITY];

        top = -1;

    }

    public boolean isEmpty() {

        return top < 0;

    }
    
    public void push(T item) {

        if (top == items.length - 1)
            expandCapacity();

        top++;

        items[top] = item;

    }
    
    private void expandCapacity() {

        Object[] larger = new Object[2 * items.length];

        for (int i = 0; i <= top; i++) {

            larger[i] = items[i];

        }

        items = larger;

    }
    
    public T pop() {

        if (isEmpty()) {
            return null;
        }

        T returnValue = (T) items[top];

        items[top] = null;

        top--;

        return returnValue;

    }
    
    public T top() {

        if (isEmpty()) {
            return null;
        }

        return (T) items[top];

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

}