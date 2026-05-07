package Basic;

import java.util.Scanner;
/* 
public class SumOdd {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the last number=");
        int number=input.nextInt();
        int sum=0;
        int i=1;
        while (i<=number)
            {
                sum+=i;
                i+=2;

            }
            System.out.println("sum pf all odd number="+sum);
         
            
        }
    }
*//* 
   
   public class SumOdd {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("enter the last number=");
         int number = input.nextInt();
         int sum = OddSum(number);
         System.out.println(sum);
   
     }
   
     public static int OddSum(int number) {
         int sum = 0;
         for (int i = 1; i <= number; i += 2) {
             sum += i;
         }
         return sum;
     }
   }
   */

public class SumOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the last number= ");
        int number = input.nextInt();
        int sum = 0;
        for (int i = 1; i <= number; i += 2) {
            sum += i;
        }
        System.out.println("SUM= " + sum);

    }
}