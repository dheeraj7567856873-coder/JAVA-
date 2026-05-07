package Basic;

import java.util.Scanner;

/* 
public class Prime {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number=");
        int number=input.nextInt();
        int i=2;
        while(i<number)
        {
            if(number%i==0)
            {
                System.out.println("not prime number");
                return;
            }
            i++;
        }
        System.out.println("prime number");
    }
    
}

*//* 
    
    public class Prime {
      public static void main(String[] args) {
          Scanner input=new Scanner(System.in);
          System.out.println("enter the number=");
          int number=input.nextInt();
          for(int i=2;i<number;i++)
          {
              if(number%i==0)
              {
                  System.out.println("not prime number");
                  return;
              }
          }
          System.out.println("prime number");
    
      }
      
    }
    
    */
public class Prime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number=");
        int number = input.nextInt();
        boolean isPrime = isPrime(number);
        if (isPrime) {
            System.out.println("prime number");
        } else {
            System.out.println("not prime");
        }
    }

    public static boolean isPrime(int number) {
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}