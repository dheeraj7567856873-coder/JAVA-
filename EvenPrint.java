package Basic;


/* 
import java.util.Scanner;

public class EvenPrint {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter the last number=");
        int number=input.nextInt();
        for(int i=1;i<=number;i++)
        {
            if(i%2==1)
            {
                continue;
            }
            System.out.print("  "+i);
        }


    }
    
}

*/


import java.util.Scanner;

public class EvenPrint {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any number=");
        int number=sc.nextInt();
        if(number%2==0)
        {
            System.out.println("EVEN NUMBER");
            System.out.println(number);
        }
        else
        {
            System.out.println("ODD NUMBER");
            System.out.println(-number);
        }

    }
    
}