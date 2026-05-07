package Basic;

import java.util.Scanner;

public class SumDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number=");
        double number = input.nextDouble();
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;

        }
        System.out.println("sum of all digit =" + sum);
    }

}
/*
 * public class SumDigit {
 * 
 * public static void main(String[] args) {
 * Scanner input = new Scanner(System.in);
 * System.out.println("enter the number=");
 * int number = input.nextInt();
 * int sum = Sum(number);
 * System.out.println("SUM OF DIGIT= " + sum);
 * }
 * 
 * public static int Sum(int number) {
 * int sum = 0;
 * 
 * for (; number > 0; number = number / 10) {
 * int digit = number % 10;
 * sum = sum + digit;
 * }
 * 
 * return sum;
 * }
 * }
 */
