package Basic;

import java.util.Scanner;

public class IntegerOrnot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter any number=");
        double number = input.nextDouble();

        int x = (int) number;

        if (number - x > 0) {
            System.out.println("not integer");
        } else {
            System.out.println("integer");
        }
    }
}
