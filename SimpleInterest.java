package Basic;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the principle value=");
        int principle=input.nextInt();
        System.out.println("enter the rate=");
        int rate=input.nextInt();
        System.out.println("enter the  time=");
        int time=input.nextInt();
        double interest=(principle*rate*time)/100;
        System.out.println("interest="+interest);
    }
    
}
