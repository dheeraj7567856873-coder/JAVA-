import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size=input.nextInt();
        int[] array =new int[size];
        for(int i=0;i<size;i++)
        {
            if(size==0)
            {
                System.out.println("you are not enter any element in array= ");
            }
            else{
                System.out.println("enter the "+ (i+1)+ " element in array=");
                array[i]=input.nextInt();
            }

    }
    System.out.println("======after reversing the array=====");
    for(int i=size-1;i<size;i--)
    {
        System.out.println(array[i]);
        if(i==0)
        break;

    }
}


    
}
 