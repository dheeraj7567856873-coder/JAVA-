package Basic;

import java.util.Scanner;

public class ProfitLoss {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the cost=");
        int cost = input.nextInt();
        System.out.println("enter the selling price=");
        int selling = input.nextInt();
        if (cost > selling) {
            System.out.println("Loss");
        } else {
            System.out.println("Profit");
        }
    }
}
