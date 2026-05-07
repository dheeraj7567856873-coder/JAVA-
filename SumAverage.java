
import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size = input.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.println("enter the  element in array=");
            array[i] = input.nextInt();
        }
        for (int i = 0; i < size; i++) {
            System.out.println("element in array is=" + array[i]);
        }
        
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += array[i];
        }
        System.out.println("total sum of element in array=" + sum);
        System.out.println("avarage of array=" + (sum / size));
    }

}
