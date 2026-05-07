package Basic;

import java.util.Scanner;
/* 
public class OddPrint {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter the last number=");
        int number=input.nextInt();
        for(int i=1;i<=number;i++)
        {
            if(i%2==0)
            {
                continue;
            }
            System.out.print("  "+i);
        }
    }
    
}

*/

public class OddPrint {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the last number=");
        int number = input.nextInt();
        for (int i = 1; i <= number; i += 2) {
            System.out.print("  " + i);
        }
    }

}