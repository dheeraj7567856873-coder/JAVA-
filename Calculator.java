package Basic;

import java.util.Scanner;

/* 
import java.util.Scanner;

public class CalculaterSwitch {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the first number=");
        int first=sc.nextInt();
        System.out.println("enter the second number=");
        int second=sc.nextInt();
        System.out.println("WHAT OPRATION YOU WANT TO DO=");
        String opration=sc.next();
        int output=switch (opration)
        {
            case "+" ->first+second;
            case "-" ->first-second;
            case "*" ->first*second;
            case "/" ->first/second;
            case "%" ->first%second;
            default -> -1;
        };
        System.out.println(output);

    }
    
}
     */
/* 

import java.util.Scanner;

public class Calculater {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("WELCOME TO MY ARIHTMETIC CALCULATER");
    System.out.println("enter the first number=");
    double first=input.nextDouble();
    System.out.println("enter the second number=");
    double second=input.nextDouble();
    System.out.println("add="+(first+second));
    System.out.println("subtract="+(first-second));
     System.out.println("multiplication="+(first*second));
      System.out.println("division="+(first/second));
       System.out.println("moduls="+(first%second));


    }
}   


public class Calculater {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number=");
        int first = input.nextInt();
        System.out.println("enter the second number=");
        int second = input.nextInt();

        System.out.println("enter what you want to do=");
        String opration = input.next();

        switch (opration) {
            case "+":
                int sum = first + second;
                System.out.println("SUM OF TWO NUMBER=  " + sum);
                break;
            case "-":
                int subtract = first - second;
                System.out.println("SUBTRACTION OF TWO NUMBER= " + subtract);
                break;
            case "*":
                int multiplication = first * second;
                System.out.println("MULTIPLICATION OF TWO NUMBER= " + multiplication);
                break;
            case "/":
                int division = first / second;
                System.out.println("DIVISION OF TWO NUMBER= " + division);
                break;

            case "%":
                int remainder = first % second;
                System.out.println("RESULT= " + remainder);
                break;
            default:
                System.out.println("please enter the valid opration");
                break;
        }
    }
}
*/

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Simple Calculator");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result;

        switch (op) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    sc.close();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operator.");
                sc.close();
                return;
        }

        System.out.println("Result: " + result);
        sc.close();
    }
}