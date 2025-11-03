import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World");

        Queue<Integer> queue = new LinkedList<>();
        System.out.println("Queue initial state: " +  queue);
        System.out.println("Is queue empty? " + queue.isEmpty());

        queue.offer(15);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Is queue empty? " + queue.isEmpty());
        System.out.println("Queue state 1: " +  queue);

        System.out.println("Queue first element = " + queue.peek());

        int removed = queue.poll();
        System.out.println("Queue removed element = " + removed);
        System.out.println("Queue state 2: " +  queue);
    }
}