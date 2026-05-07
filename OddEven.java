package Basic;

import java.util.Scanner;
/* 
public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any number=");
        int number = sc.nextInt();
        String result = number % 2 == 0 ? "even" : "odd";
        System.out.println(result);
    }
}


*/

public class OddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number =");
        int number = input.nextInt();

        String result = (number % 2 == 0) ? "EVEN NUMBER" : "ODD NUMBER";
        System.out.println(result);
    }
}