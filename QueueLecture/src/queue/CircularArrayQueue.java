package queue;

public class CircularArrayQueue<Type> implements Queue<Type> {

    private Object[] items = new Object[5];

    private int front = 0;

    private int back = items.length - 1;

    private int count = 0;

    public void enqueue(Type item) {

        if (count == items.length) {
            expandCapacity();
        }

        back = (back + 1) % items.length;

        items[back] = item;

        count++;
    }

    private void expandCapacity() {

        Object[] larger = new Object[items.length * 2];

        for (int i = 0; i < count; i++) {

            larger[i] = items[(front + i) % items.length];

        }

        items = larger;

        front = 0;

        back = count - 1;
    }

    public Type dequeue() {

        if (isEmpty()) {
            return null;
        }

        Type retVal = (Type) items[front];

        items[front] = null;

        front = (front + 1) % items.length;

        count--;

        return retVal;
    }

    public Type front() {

        return isEmpty() ? null : (Type) items[front];

    }

    public boolean isEmpty() {

        return count == 0;

    }

    public int size() {

        return count;

    }
}