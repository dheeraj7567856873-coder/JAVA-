package Basic;

import java.util.Scanner;
/* 
public class Greatest {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the first number=");
        int first=input.nextInt();
        System.out.println("enter the second number=");
        int second=input.nextInt();
        System.out.println("enter the third number=");
        int third=input.nextInt();
        if(first>=second && first>=third)
        {
            System.out.println("first number is greter number");
        }
        else if(second>third)
        {
            System.out.println("second number is greter number");
        }
        else
        {
            System.out.println("third number is greter number");
        }

    }
    
}

*/
public class Greatest {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the first number=");
        int first=input.nextInt();
        System.out.println("enter the second number=");
        int second=input.nextInt();
        int greter=first>second?first:second;
        System.out.println("greter number is  "+greter);
    }
    
}
