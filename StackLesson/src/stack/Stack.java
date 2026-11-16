package stack;

public interface Stack<T> {

    boolean isEmpty();

    void push(T item);

    T pop();

    T top();

}