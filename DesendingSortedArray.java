


    import java.util.Scanner;

    public class DesendingSortedArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the size of array=");
        int size=input.nextInt();
        int [] array=new int[size];
        for(int i=0;i<size;i++)
        {
            if(size==0)
            {
                System.out.println("YOU ARE NOT ENTERD THE ELEMENT IN ARRAY");
            }
            else
            {
                System.out.println("enter the "+(i+1)+" elemnt in the array=");
                array[i]=input.nextInt();

            }
        }
        boolean isSorted=true;
        for(int i=0;i<size-1;i++)
        {
         if(array[i]<array[i+1])
         {
            isSorted=false;
            break;
         }
        }
        if(isSorted)
        {
            System.out.println("array is sorted in DECENDING ORDER order");
        }
    
        else
        {
            System.out.println("array is not sorted in DECENDING order");
        }
    }

}

    

