import java.util.*;
public class DupEleHM {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 20, 50};
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;
        for (int num : arr) {
            if (set.contains(num)) {
                System.out.println("Duplicates Found: " + num);
                found = true;
                break;
            } else {
                set.add(num);
            }
        }
        if (!found) {
            System.out.println("No duplicates");
        }
    }
}
