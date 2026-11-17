package stack;

import java.util.List;

public class ListStack<T> implements Stack<T> {

    private List<T> list;

    public ListStack(List<T> list) {
        this.list = list;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void push(T item) {
        list.add(0, item);
    }

    public T pop() {
        return isEmpty() ? null : list.remove(0);
    }
    
    public T top() {
        return isEmpty() ? null : list.get(0);
    }
    
    
    
    
    
    
    
    
    
    
}