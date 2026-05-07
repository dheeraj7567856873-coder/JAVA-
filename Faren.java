package Basic;

import java.util.Scanner;

public class Faren {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the tempreture in farenheight=");
        int temp=input.nextInt();
        double celcius=(temp-32)*5/9;
        System.out.println("CELCIUS="+celcius);
        
    }
    
}
