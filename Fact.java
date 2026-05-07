package Basic;

import java.util.Scanner;
/* 
public class Fact {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number=");
        int number=input.nextInt();
        long fact=1;
        int i=2;
        if(number<2)
        {
            System.out.println(1);
        }
        while (i<=number) {
            fact*=i;
            i++;
        }
        System.out.println("fact="+fact);
        
    }
    
}
*/ /* 
     
     public class Fact {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("enter the number=");
         int number = input.nextInt();
         long fact = 1;
         if (number < 2) {
             System.out.println(1);
         }
         for (int i = 2; i <= number; i++) {
             fact *= i;
         }
         System.out.println("fact= " + fact);
     }
     }
     
     */

public class Fact {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number=");
        int number = input.nextInt();
        long fact = factorial(number);
        System.out.println("factorial=" + fact);
    }

    public static long factorial(int number) {
        if (number < 2) {
            System.out.println(1);
        }
        long fact = 1;
        for (int i = 2; i <= number; i++) {
            fact *= i;
        }
        return fact;

    }
}
