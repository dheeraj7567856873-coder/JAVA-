package Basic;

import java.util.Scanner;

/* 
import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the day number=");
        int day=input.nextInt();
        switch(day)
        {
            case 1:
            System.out.println("MONDAY");
            break;
            case 2:
            System.out.println("TUESDAY");
            break;
            case 3:
            System.out.println("WEDNESSDAY");
            break;
            case 4:
            System.out.println("THRUSDAY");
            break;
            case 5:
            System.out.println("FRIDAY");
            break;
            case 6:
            System.out.println("SATURDAY");
            break;
            case 7:
            System.out.println("SUNDAY");
            break;
            default:
            System.out.println("INVILED NUMBER PLEASE ENTER A VALID NUMBER");
            break;
        }
    }
    
}

*/


/* 

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the day number=");
        int day=sc.nextInt();
        String output=switch (day)
         {
            case 1 ->"MONDAY";
            case 2 ->"TUESDAY";
            case 3 ->"WEDNESSDAY";
            case 4 ->"THRUSDAY";
            case 5 ->"FRIDAY";
            case 6 ->"SATURDAY";
            case 7 ->"SUNDAY";
            default ->"INVAILID";
    };
    System.out.println(output);
    
}
}

*/

/* 

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the month number=");
        int number=sc.nextInt();
        String output=switch(number)
        {
            case 1->"JANUARY";
            case 2->"FEBRUARY";
            case 3->"MARCH";
             case 4->"APRAIL";
              case 5->"MAY";
               case 6->"JUNE";
                case 7->"JULY";
                 case 8->"AUGUST"; 
                  case 9->"SEPTEMBER";
                   case 10->"OCTOBER";
                    case 11->"NOVEMBER";
                     case 12->"DECEMBER";
                      default->"INVILED";


        };
        System.out.println(output);
    }
    
}


*/
public class Switch {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the month number=");
        int day=input.nextInt();
        switch(day)
        {
            case 1:
            System.out.println("JANUARY");
            break;
            case 2:
            System.out.println("FEBRUARY");
            break;
            case 3:
            System.out.println("MARCH");
            break;
            case 4:
            System.out.println("APRAIL");
            break;
            case 5:
            System.out.println("MAY");
            break;
            case 6:
            System.out.println("JUNE");
            break;
            case 7:
            System.out.println("JULY");
            break;
            case 8:
            System.out.println("AUGUST");
            break;
            case 9:
            System.out.println("SEPTEMBER");
            break;
            case 10:
            System.out.println("OCTOBER");
            break;
            case 11:
            System.out.println("NOVEMBER");
            break;
            case 12:
            System.out.println("DECEMBER");
            break;
            default:
            System.out.println("INVILED NUMBER PLEASE ENTER A VALID NUMBER");
            break;
        }
    }
    
}

