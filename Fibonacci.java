package Basic;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the last number you want to print=");
        int number = input.nextInt();
        if (number < 0)
            return;
        System.out.print(" 0 ");
        if (number == 0)
            return;
        System.out.print(" 1 ");
        int first = 0, second = 1;
        while (first + second <= number) {
            int third = first + second;
            System.out.print(third + "   ");
            first = second;
            second = third;
        }
    }

}
