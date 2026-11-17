package queue;

import java.util.ArrayList;
import java.util.List;

public class ListQueue<Type> implements Queue<Type> {

    private final List<Type> list = new ArrayList<>();

    public void enqueue(Type item) {

        list.add(item);

    }

    public Type dequeue() {

        return isEmpty() ? null : list.remove(0);

    }

    public Type front() {

        return isEmpty() ? null : list.get(0);

    }

    public boolean isEmpty() {

        return list.isEmpty();

    }

    public int size() {

        return list.size();

    }

}
