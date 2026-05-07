package Basic;

import java.util.Scanner;
/* 
public class Swap {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the first number=");
        int first=input.nextInt();
        System.out.println("enter the second number=");
        int second=input.nextInt();
        int c=first;
        first=second;
        second=c;
        System.out.println("AFTER SWAPPUNG:");
        System.out.println("first number ="+first);
        System.out.println("second number="+second);

    }
    
}

*/
public class Swap {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter the first number=");
        int first=input.nextInt();
        System.out.print("enter the second number=");
        int second=input.nextInt();
        System.out.println("\nBefore swapping\n");
        System.out.println("first number is = " + first);
        System.out.println("second number is = " + second);

        first = first + second;
        second = first - second;
        first= first - second;

        System.out.println("\nAfter swapping\n");
        System.out.println("first number is = " + first);
        System.out.println("second number is = " + second);
    }
}

