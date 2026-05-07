
import java.util.Scanner;

public class SecondMaxNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array=: ");
        int size = sc.nextInt();

        if (size < 2) {
            System.out.println("Need at least 2 numbers.");
            return;
        }

        int[] arr = new int[size];

        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        Integer max = null;
        Integer secondMax = null;

        for (int x : arr) {
            if (max == null || x > max) {
                secondMax = max;
                max = x;
            } else if (x < max && (secondMax == null || x > secondMax)) {
                secondMax = x;
            }
        }

        if (secondMax == null) {
            System.out.println("There is no second distinct maximum (all numbers equal).");
        } else {
            System.out.println("Second maximum number = " + secondMax);
        }
    }
}