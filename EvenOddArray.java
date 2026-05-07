import java.util.Scanner;
/* 
public class EvenOddArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size = input.nextInt();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("enter the element in array=");
            array[i] = input.nextInt();

        }

        for (int i = 0; i < size; i++) {
            if (array[i] % 2 == 0) {
                System.out.println(array[i]);
            }
        }

    }
}
*/

import java.util.Scanner;

public class EvenOddArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the size of array=");
        int size = input.nextInt();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("enter the element in array=");
            array[i] = input.nextInt();

        }

        for (int i = 0; i < size; i++) {
            if (array[i] % 2 != 0) {
                System.out.println(array[i]);
            }
        }

    }
}
