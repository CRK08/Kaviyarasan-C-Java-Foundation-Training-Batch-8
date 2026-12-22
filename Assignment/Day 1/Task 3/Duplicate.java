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

public class Duplicate {
    public static void main(String[] args) throws IOException {
        FileReader file = new FileReader("D:\\Hexaware\\Tasks\\Assignment\\Day 1\\Set 1\\Dataset\\order1.csv");
        BufferedReader read = new BufferedReader(file);
        read.readLine();
        String line;
        HashMap<String, Order> seen = new HashMap<>();
        while ((line = read.readLine()) != null) {
            String[] val = line.split(",");
            int oId = Integer.parseInt(val[0]);
            int cId = Integer.parseInt(val[1]);
            double amt = Double.parseDouble(val[2]);
            String created = val[3];
            Order order = new Order(oId, cId, amt, created);
            String key = cId + "|" + amt + "|" + created;
            if (seen.containsKey(key)) {
                Order pre = seen.get(key);
                System.out.println("Duplicate Found:");
                System.out.println("Original Order ID: " + pre.oId);
                System.out.println("Duplicate Order ID: " + order.oId);
                System.out.println("Customer ID: " + cId);
                System.out.println("Amount: " + amt);
                System.out.println("Created At: " + created);
            } else {
                seen.put(key, order);
            }
        }
        read.close();
    }
}