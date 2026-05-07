import java.lang.reflect.Array;
import java.util.Scanner;

public class ProductArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size = input.nextInt();
        int[] array = new int[size];

        System.out.print("enter the elemnt int array=");
        for (int i = 0; i < size; i++) {
            array[i] = input.nextInt();
        }
        for (int i = 0; i < size; i++) {
            if (i % 2 == 0) {
                array[i] *= 2;
            } else {
                array[i] += 10;
            }
            System.out.print("  " + array[i]);
        }
    }
}
