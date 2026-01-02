import java.util.PriorityQueue;

public class MinHeap{
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(5);
        pq.offer(3);
        pq.offer(-3);
        pq.peek();
        pq.element();
        pq.poll();
        pq.remove();

        int n = pq.size();
        boolean e = pq.isEmpty();
        System.out.println(n + ", " + e + ", " + pq.peek());
    }
}