package Basic;

import java.util.Scanner;
/* 
public class NumberDivisible {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("enter the number=");
        int number = input.nextInt();

        if (number > 999 && number < 10000) {
            System.out.println(" 4 digit number ");
        } else {
            System.out.println("not a 4 digit number please give only 4 digit numer=");
        }

    }
}
*/

public class NumberDivisible {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number=");
        int number = input.nextInt();

        if (number % 5 == 0 && number % 3 == 0) {
            System.out.println("your number is divisible by 5 or 3 both");
        } else {
            System.out.println("your number is not divisible by 5 or 3 both");
        }
    }
}