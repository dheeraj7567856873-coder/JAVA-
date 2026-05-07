package Basic;

import java.util.Scanner;

public class Posative {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number=");
        int number=input.nextInt();
        if(number>0){
            System.out.println("posative number");
        }
        else if(number==0){
            System.out.println("zero number");

        }
        else{
            System.out.println("negative number");
        }
        
    }
    
}
