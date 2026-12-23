import java.io.*;
import java.util.*;

class Order {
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
public class Search {
    static Order LS(ArrayList<Order> ord, int tar) {
        for (Order o : ord) {
            if (o.oId == tar) {
                return o;
            }
        }
        return null;
    }
    static Order BS(ArrayList<Order> ord, int tar) {
        int l = 0;
        int h = ord.size() - 1;
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (ord.get(mid).oId == tar)
                return ord.get(mid);
            else if (ord.get(mid).oId > tar)
                h = mid - 1;
            else
                l = mid + 1;
        }
        return null;
    }
    public static void main(String[] args) throws IOException {
        FileReader file = new FileReader("D:\\Hexaware\\Tasks\\Assignment\\Day 1\\Set 1\\Dataset\\orders.csv");
        BufferedReader read = new BufferedReader(file);
        read.readLine();
        String line;
        ArrayList<Order> ords = new ArrayList<>();
        while ((line = read.readLine()) != null) {
            String[] val = line.split(",");
            int oId = Integer.parseInt(val[0]);
            int cId = Integer.parseInt(val[1]);
            double amt = Double.parseDouble(val[2]);
            String created = val[3];
            Order order = new Order(oId, cId, amt, created);
            ords.add(order);
        }
        read.close();
        Scanner ac = new Scanner(System.in);
        System.out.print("Enter ID to Search:");
        int tar = ac.nextInt();
        long start = System.nanoTime();

        Order re = LS(ords, tar);
        if (re != null) {
            System.out.println("Order found - Customer ID " + re.cId + " Amount: " + re.amt + " Created: " + re.created);
        } else {
            System.out.println("Order not found.");
        }
        long end = System.nanoTime();
        long duration = end - start;
        System.out.println("Linear Search Execution time: " + duration + " ns");
        start = System.nanoTime();
        re = BS(ords, tar);
        if (re != null) {
            System.out.println("Order found - Customer ID " + re.cId + " Amount: " + re.amt + " Created: " + re.created);
        } else {
            System.out.println("Order not found.");
        }
        end = System.nanoTime();
        duration = end - start;
        System.out.println("Binary Search Execution time: " + duration + " ns");
        ac.close();
    }
}