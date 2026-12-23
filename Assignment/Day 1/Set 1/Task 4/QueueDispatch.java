import java.util.*;
public class QueueDispatch {
    static class Order {
        int oId;
        int cId;
        double amt;
        String created;
        Order(int oId, int cId, double amt, String created) {
            this.oId = oId;
            this.cId = cId;
            this.amt = amt;
            this.created = created;
        }
    }
    static ArrayList<Order> queue = new ArrayList<>();
    static void enqueue(Order order) {
        queue.add(order);
    }
    static Order dequeue() {
        if (queue.isEmpty()) return null;
        return queue.remove(0);
    }
    static Order peek() {
        if (queue.isEmpty()) return null;
        return queue.get(0);
    }
    public static void main(String[] args) {
        Order[] orders = {
            new Order(1001, 301, 200, "2026-12-01"),
            new Order(1002, 302, 250, "2026-12-02"),
            new Order(1003, 303, 150, "2026-12-03"),
            new Order(1004, 304, 300, "2026-12-04"),
            new Order(1005, 305, 450, "2026-12-05")
        };
        System.out.println("MANUAL QUEUE");
        long start1 = System.nanoTime();
        for (Order o : orders) {
            enqueue(o);
        }
        System.out.println("Next Order: " + peek().oId);
        while (!queue.isEmpty()) {
            Order o = dequeue();
            System.out.println("Dispatched Order: " + o.oId);
        }
        long end1 = System.nanoTime();
        System.out.println("\nBUILT-IN QUEUE");
        Queue<Order> builtQueue = new ArrayDeque<>();
        long start2 = System.nanoTime();
        for (Order o : orders) {
            builtQueue.offer(o);
        }
        System.out.println("Next Order: " + builtQueue.peek().oId);

        while (!builtQueue.isEmpty()) {
            Order o = builtQueue.poll();
            System.out.println("Dispatched Order: " + o.oId);
        }
        long end2 = System.nanoTime();
        System.out.println("\nPERFORMANCE COMPARISON");
        System.out.println("Manual Queue: " + (end1 - start1) + " ns");
        System.out.println("Built-in Queue: " + (end2 - start2) + " ns");
    }
}