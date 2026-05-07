package Basic;

import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO SET YOUR PASSWORD");
        String password;
        do {
            System.out.print("PLEASE enter the password=");
            password = input.next();
        } while (!isValidPassword(password));
        System.out.println("...THANK FOR ENTERING THE PASSWORD...");
    }

    public static boolean isValidPassword(String password) {
        return password.length() > 6;
    }
}
