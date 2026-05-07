package Basic;

public class method {

    public static int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = addNumbers(10, 20);
        System.out.println("Sum is " + result);
    }
}

/*
 * public class method {
 * 
 * public static void addNumbers(int a, int b) {
 * int sum = a + b;
 * System.out.println("Sum is " + sum);
 * }
 * 
 * public static void main(String[] args) {
 * addNumbers(15, 25);
 * }
 * }
 */

/*
 * import java.util.Scanner;
 * 
 * public class method {
 * public static void main(String[] args) {
 * 
 * Scanner sc = new Scanner(System.in);
 * 
 * System.out.print("Enter first number: ");
 * int a = sc.nextInt();
 * 
 * System.out.print("Enter second number: ");
 * int b = sc.nextInt();
 * 
 * int sum = a + b;
 * System.out.println("Sum is " + sum);
 * 
 * sc.close();
 * }
 * }
 * 
 */

/*
 * 
 * public class method{
 * int sum;
 * 
 * method(int a, int b) {
 * sum = a + b;
 * System.out.println("Sum is " + sum);
 * }
 * 
 * public static void main(String[] args) {
 * method obj = new method(40, 50);
 * }
 * }
 */