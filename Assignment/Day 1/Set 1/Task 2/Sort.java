import java.io.*;
import java.util.*;

class Order {
    int oId, cId;
    double amt;
    String created;

    Order(int oId, int cId, double amt, String created) {
        this.oId = oId;
        this.cId = cId;
        this.amt = amt;
        this.created = created;
    }
}

public class Sort {
    static void bubSort(ArrayList<Order> ord) {
        for (int i = 0; i < ord.size() - 1; i++) {
            for (int j = 0; j < ord.size() - 1 - i; j++) {
                if (ord.get(j).amt < ord.get(j + 1).amt) {
                    Order temp = ord.get(j);
                    ord.set(j, ord.get(j + 1));
                    ord.set(j + 1, temp);
                }
            }
        }
    }

    static void merSort(ArrayList<Order> ord2) {
        divide(ord2, 0, ord2.size() - 1);
    }

    static void divide(ArrayList<Order> ord, int low, int high) {
        if (low < high) {
            int mid = low + (high - low) / 2;

            divide(ord, low, mid);
            divide(ord, mid + 1, high);

            merge(ord, low, mid, high);
        }
    }

    static void merge(ArrayList<Order> ord, int low, int mid, int high) {

        ArrayList<Order> temp = new ArrayList<>();

        int i = low;
        int j = mid + 1;

        while (i <= mid && j <= high) {

            if (ord.get(i).amt >= ord.get(j).amt) {
                temp.add(ord.get(i));
                i++;
            } else {
                temp.add(ord.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(ord.get(i));
            i++;
        }

        while (j <= high) {
            temp.add(ord.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            ord.set(low + k, temp.get(k));
        }
    }

    public static void main(String[] args) throws IOException {
        FileReader file = new FileReader("D:\\Hexaware\\Tasks\\Assignment\\Day 1\\Set 1\\Dataset\\order1.csv");
        BufferedReader read = new BufferedReader(file);
        read.readLine();
        String line;
        ArrayList<Order> ord1 = new ArrayList<>();
        ArrayList<Order> ord2 = new ArrayList<>();
        ArrayList<Order> ord3 = new ArrayList<>();
        while ((line = read.readLine()) != null) {
            String[] val = line.split(",");
            int oId = Integer.parseInt(val[0]), cId = Integer.parseInt(val[1]);
            double amt = Double.parseDouble(val[2]);
            String created = val[3];
            Order order = new Order(oId, cId, amt, created);
            ord1.add(order);
            ord2.add(order);
            ord3.add(order);
        }
        read.close();
        long start = System.nanoTime();
        bubSort(ord1);
        long end = System.nanoTime();
        System.out.println("Bubble Sort Time: " + (end - start) + " ns");
        start = System.nanoTime();
        merSort(ord2);
        end = System.nanoTime();
        System.out.println("Merge Sort Time: " + (end - start) + " ns");
        start = System.nanoTime();
        Collections.sort(ord3, (a, b) -> Double.compare(b.amt, a.amt));
        end = System.nanoTime();
        System.out.println("Built-in function Time: " + (end - start) + " ns");
    }
}