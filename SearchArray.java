
import java.util.Scanner;

public class SearchArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the sixze of array=");
        int size = input.nextInt();
        int[] array = new int[size];
        System.out.print("enter the element in array=");
        for (int i = 0; i < size; i++) {
            array[i] = input.nextInt();

        }
        System.out.println("enter the number you want to search=");
        int number = input.nextInt();
        boolean found = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                System.out.println("item found at index number=" + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("item not found");
        }
        input.close();
    }

}

/*
 * public class SearchArray {
 * public static void main(String[] args) {
 * Scanner input = new Scanner(System.in);
 * System.out.print("enter the size of array=");
 * int size = input.nextInt();
 * int[] array = new int[size];
 * for (int i = 0; i < size; i++) {
 * System.out.print("enter the " + (i + 1) + " element in array=");
 * array[i] = input.nextInt();
 * }
 * int count = 0;
 * System.out.println("enter the element what you want to search=");
 * int search = input.nextInt();
 * for (int number : array) {
 * if (number == search) {
 * count++;
 * }
 * }
 * System.out.println("element in array " + count + " times");
 * }
 * 
 * }
 * 
 * /*
 * public class SearchArray {
 * 
 * public static void main(String[] args) {
 * Scanner input = new Scanner(System.in);
 * System.out.print("enter the size of array=");
 * int size = input.nextInt();
 * int[] array = new int[size];
 * for (int i = 0; i < size; i++) {
 * System.out.print("enter the " + (i + 1) + " element in array=");
 * array[i] = input.nextInt();
 * }
 * System.out.println("enter number you want to search=");
 * int number = input.nextInt();
 * boolean isFound = isFound(array, number);
 * if (isFound) {
 * System.out.println("your number is found");
 * } else {
 * System.out.println("your number is not found");
 * }
 * }
 * 
 * public static boolean isFound(int[] array, int number) {
 * int index = 0;
 * while (index < array.length) {
 * if (array[index] == number) {
 * return true;
 * }
 * index++;
 * }
 * return false;
 * }
 * }
 */