package queue;

public interface Queue<Type> {

    void enqueue(Type item);

    Type dequeue();

    Type front();

    boolean isEmpty();

    int size();

}