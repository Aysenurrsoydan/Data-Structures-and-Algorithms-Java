package queue;

public class QueueDemo {

    public static void main(String[] args) {

        Queue<Integer> queue1 = new LinkedListQueue<>();

        queue1.enqueue(5);
        queue1.enqueue(3);
        queue1.enqueue(2);

        System.out.println("Front: " + queue1.front());
        System.out.println("Size: " + queue1.size());

        System.out.println("Removed: " + queue1.dequeue());

        System.out.println("Front: " + queue1.front());
        System.out.println("Size: " + queue1.size());

        
        Queue<Integer> queue2 = new CircularArrayQueue<>();

        queue2.enqueue(10);
        queue2.enqueue(20);
        queue2.enqueue(30);
        queue2.enqueue(40);
        queue2.enqueue(50);

        System.out.println(queue2.dequeue());
        System.out.println(queue2.dequeue());

        queue2.enqueue(60);
        queue2.enqueue(70);

        System.out.println("Front: " + queue2.front());

        System.out.println("Size: " + queue2.size());

        queue2.enqueue(80);

        while (!queue2.isEmpty()) {

            System.out.println(queue2.dequeue());

        }
    }
}