package Basic;

import java.util.Scanner;
/* 
class AgeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to age calculator");
        System.out.print("Please enter your age: ");
        int age = input.nextInt();

        if (age >= 65) {
            System.out.println("You are a senior citizen");
        } else if (age >= 20) {
            System.out.println("You are an adult");
        } else if (age >= 13) {
            System.out.println("You are a teenager");
        } else {
            System.out.println("You are a child");
        }
    }
}

*/

public class AgeCalculater {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int age;
        do {
            System.out.println("enter your age=");
            age = input.nextInt();

        } while (age < 1 || age > 99);
        System.out.println("your age is=" + age);

    }
}
