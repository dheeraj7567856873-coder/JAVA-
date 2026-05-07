import java.util.Scanner;

public class NameArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter the size of array=");
        int size = input.nextInt();
        String[] array = new String[size];

        for (int i = 0; i < size; i++) {
            System.out.print("enter the " + (i + 1) + " name = ");
            array[i] = input.next();
        }
        System.out.println("your name is=");
        for (int i = 0; i < size; i++) {
            System.out.print("  " + array[i]);
        }
    }
}
