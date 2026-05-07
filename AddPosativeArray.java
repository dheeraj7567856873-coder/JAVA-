

import java.util.Scanner;

public class AddPosativeArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size=input.nextInt();
        int [] array=new int[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("enter the "+(i+1)+" element in array=");
         array[i]=input.nextInt();
        }
        int sum=0;
        for (int number : array) {
            if(number<0)
            {
                continue;
            }
            sum+=number;
        }
        System.out.println("SUM OF ALL POSATIVE NUMBER= "+sum);


    }
    
}
