import java.util.HashMap;
public class FreqEleHashMap {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 20, 10};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int count = map.getOrDefault(arr[i], 0);
            map.put(arr[i], count + 1);
        }
        System.out.println(map);
    }
}
