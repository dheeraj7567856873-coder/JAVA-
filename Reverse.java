package Basic;

import java.util.Scanner;
/* 
public class Reverse {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter any number=");
        int number=input.nextInt();
        int newnumber=0;
        while (number>0)
         {
            int digit=number%10;
            newnumber=newnumber*10+digit;
            number/=10;
        }
        System.out.println(newnumber);
        
    }
    
}

*/

public class Reverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter any number=");
        int number = input.nextInt();
        int reverse = reverse(number);
        System.out.println(reverse);
    }

    public static int reverse(int number) {
        int newnumber = 0;
        while (number > 0) {
            int digit = number % 10;
            newnumber = newnumber * 10 + digit;
            number /= 10;
        }
        return newnumber;
    }
}
