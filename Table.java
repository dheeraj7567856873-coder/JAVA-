package Basic;

import java.util.Scanner;

/* 
public class Table {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter the table what you want to print=");
        int number=input.nextInt();
        int i=1;
        while(i<=10)
        {
            System.out.println(number*i);
            i++;
        }

    }
    
}



import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number=");
        int number=sc.nextInt();
        for(int i=1;i<=10;i++)
        {
            System.out.println(number*i);
        }


    }
    
}

*//* 
        public class Table {
          public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.print("enter the number what you want to print=");
              int number = input.nextInt();
              table(number);
        
          }
        
          public static void table(int number) {
              for (int i = 1; i <= 10; i++) {
                  System.out.println(number * i);
              }
        
          }
        
        }
        
        */

/* 
public class Table {
public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
 System.out.print("enter the number what you want to print=  ");
 int number = input.nextInt();
 table(number);

}

public static void table(int number) {
 for (int i = 1; i <= number; i++) {
     System.out.print(" " + i);
 }
 System.out.println();
}

}

*/
/* 

import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number=");
        int number = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number * i);
        }
    }
}

*/

public class Table {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i;
        for (i = 1; i <= 100; i++){
            if (i % 2 != 0 && i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
}