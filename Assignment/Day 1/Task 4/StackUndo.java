import java.util.*;
public class StackUndo {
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
    static class EditRecord {
        Order order;
        double oldAmount;
        EditRecord(Order order, double oldAmount) {
            this.order = order;
            this.oldAmount = oldAmount;
        }
    }
    static ArrayList<EditRecord> stack = new ArrayList<>();
    static void push(EditRecord record) {
        stack.add(record);
    }
    static EditRecord pop() {
        if (stack.isEmpty()) return null;
        return stack.remove(stack.size() - 1);
    }
    static EditRecord peek() {
        if (stack.isEmpty()) return null;
        return stack.get(stack.size() - 1);
    }
    public static void main(String[] args) {
        Order[] orders = {
            new Order(1001, 301, 200, "2026-12-01"),
            new Order(1002, 302, 250, "2026-12-02"),
            new Order(1003, 303, 150, "2026-12-03")
        };
        double[] newAmounts = {300, 410.50, 99.99};
        System.out.println("MANUAL STACK");
        long start1 = System.nanoTime();
        for (int i = 0; i < 3; i++) {
            push(new EditRecord(orders[i], orders[i].amt));
            orders[i].amt = newAmounts[i];
            System.out.println("Edited Order: " + orders[i].oId);
        }
        for (int i = 0; i < 2; i++) {
            EditRecord r = pop();
            r.order.amt = r.oldAmount;
            System.out.println("Undo Order: " + r.order.oId +
                    " Restored Amount: " + r.order.amt);
        }
        long end1 = System.nanoTime();
        System.out.println("\nBUILT-IN STACK");
        Deque<EditRecord> builtStack = new ArrayDeque<>();
        long start2 = System.nanoTime();
        Order[] builtOrders = {
            new Order(1001, 301, 200, "2026-12-01"),
            new Order(1002, 302, 250, "2026-12-02"),
            new Order(1003, 303, 150, "2026-12-03")
        };
        for (int i = 0; i < 3; i++) {
            builtStack.push(new EditRecord(builtOrders[i], builtOrders[i].amt));
            builtOrders[i].amt = newAmounts[i];
            System.out.println("Edited Order: " + builtOrders[i].oId);
        }
        for (int i = 0; i < 2; i++) {
            EditRecord r = builtStack.pop();
            r.order.amt = r.oldAmount;
            System.out.println("Undo Order: " + r.order.oId +
                    " Restored Amount: " + r.order.amt);
        }
        long end2 = System.nanoTime();
        System.out.println("PERFORMANCE COMPARISON");
        System.out.println("Manual Stack: " + (end1 - start1) + " ns");
        System.out.println("Built-in Stack: " + (end2 - start2) + " ns");
    }
}