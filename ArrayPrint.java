
/* 
public class ArrayPrint {
    public static void main(String[] args) {
       int[] array=new int[5];
       array[0]=10;
        array[1]=45;
         array[3]=67;
          array[2]=98;
           array[4]=100;
           int index=0;
           while(index<array.length)
           {
            System.out.println(array[index]);
            index++;
           } 
    }
    
}*/

import java.util.Scanner;

public class ArrayPrint {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the size of array=");
        int size = input.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("enter the element in array=");
            array[i] = input.nextInt();
            
        }
        for (int i = 0; i < size; i++) {
            System.out.print("  " + array[i]);
        }
    }

}

