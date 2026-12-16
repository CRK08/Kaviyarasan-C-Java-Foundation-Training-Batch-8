
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LearnerSearch {
    public static void main(String[] args) throws FileNotFoundException {
        String path = "D:\\Hexaware\\Assignment\\Day 1\\Capstone Dataset\\dataset\\learners.csv";
        Scanner file = new Scanner(new File(path));
        file.nextLine();

        int count = 0;

        while (file.hasNextLine()) {
            file.nextLine();
            count++;
        }
        file.close();
        Scanner ac = new Scanner(System.in);
        System.out.print("Enter Learner ID: ");
        int searchId = ac.nextInt();
        int low = 0;
        int high = count - 1;
        int mid;
        boolean found = false;
        while (low <= high) {
            mid = low + (high - low) / 2;
            file = new Scanner(new File(path));
            file.nextLine();
            file.useDelimiter("[,\\r\\n]+");
            int id = 0;
            for (int i = 0; i <= mid; i++) {
                id = file.nextInt();
                file.nextLine();
            }
            if (id == searchId) {
                System.out.println("Learner Found: " + id);
                found = true;
                file.close();
                break;
            }
            else if (id < searchId) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        if (!found) {
            System.out.println("Learner Not Found");
        }
    }
}
