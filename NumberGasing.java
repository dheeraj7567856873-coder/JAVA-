package Basic;

import java.util.Scanner;

public class NumberGasing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = 6, guess;
        System.out.println("...welcome to  number guessing game...");
        do {
            System.out.println("please guess any number between 0 to 10");
            guess = input.nextInt();
        } while (number != guess);
        System.out.println("you have succesfully guessed the number");

    }
}
