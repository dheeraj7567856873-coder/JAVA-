package Basic;

import java.util.Scanner;

public class makingTrangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("enter the first side=");
        int side1 = input.nextInt();

        System.out.println("enter the second side=");
        int side2 = input.nextInt();

        System.out.println("enter the third side=");
        int side3 = input.nextInt();

        if (side1 + side2 > side3 && side2 + side3 > side1 && side3 + side2 > side2) {
            System.out.println("valid trangle");
        } else {
            System.out.println("not valid trangle");
        }
    }
}
