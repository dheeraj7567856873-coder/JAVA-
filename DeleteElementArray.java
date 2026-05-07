

import java.util.Scanner;

public class DeleteElementArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size=input.nextInt();
        int [] array = new int[size];
        for(int i=0;i<size;i++)
        {
            if(size==0)
            {
                System.out.println("you are not enter any element in array");

            }
            else{
                System.out.println("enter the element in array=");
                array[i]=input.nextInt();

            }

        }
            System.out.println("enter that element you want to delete in array=");
            int delete=input.nextInt();
        
        

    }
    
}
