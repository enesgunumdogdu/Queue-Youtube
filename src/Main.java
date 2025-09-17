import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World");

        Queue<Integer> queue = new LinkedList<>();
        System.out.println("Queue 0.durum" +  queue);
        System.out.println("Queue boş mu?" + queue.isEmpty());

        queue.offer(15);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue boş mu?" + queue.isEmpty());
        System.out.println("Queue 1.durum" +  queue);

        System.out.println("Queue ilk elemanı= " + queue.peek());

        int removed = queue.poll();
        System.out.println("Queue çıkarılan eleman = " + removed);
        System.out.println("Queue 2.durum" +  queue);
    }
}