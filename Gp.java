package Basic;

import java.util.Scanner;

public class Gp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter how many term you want to print=");
        int number = input.nextInt();
        System.out.print("enter the first value=");
        int first = input.nextInt();
        System.out.print("enter the ratio=");
        int ratio = input.nextInt();
        for (int i = 1; i <= number; i++) {
            System.out.print(" " + first);
            first *= ratio;
        }
    }
}
