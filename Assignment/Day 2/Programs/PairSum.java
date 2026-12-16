public class PairSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 8, 9};
        int tar = 6, le = 0, ri= arr.length - 1;
        boolean found = false;
        while (le <ri) {
            int sum= arr[le] +arr[ri];
            if (sum == tar) {
                System.out.println("Pair: "+ arr[le] + ", " + arr[ri]);
                found = true;
                break;
            }
            else if (sum< tar) {
                le++;
            }
            else {
                ri--;
            }
        }
        if (!found) {
            System.out.println("Pair Not Found");
        }
    }
}
