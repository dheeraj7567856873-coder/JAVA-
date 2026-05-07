
import java.util.Scanner;

public class MaxMinArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size = input.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            if (size == 0) {
                System.out.println("YOU ARE NO INSERT ANY ELEMENT IN THE ARRAY");
            } else {
                System.out.println("enter " + (i + 1) + " number in array=");
                array[i] = input.nextInt();
            }

        }
        int max = array[0];
        for (int i = 0; i < size; i++) {
            if (max < array[i]) {
                max = array[i];
            }
        }
        int min = array[0];
        for (int i = 0; i < size; i++) {
            if (min > array[i]) {
                min = array[i];
            }
        }

        System.out.println("maximum number in the array =" + max);
        System.out.println("minimum number in the array =" + min);
    }

}
