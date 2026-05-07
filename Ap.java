package Basic;

import java.util.Scanner;

public class Ap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the Nth term=");
        int number = input.nextInt();
        for (int i = 2; i <= 3 * number - 1; i += 3) {
            System.out.print(" "+i);
        }
        System.out.println();
    }
}
