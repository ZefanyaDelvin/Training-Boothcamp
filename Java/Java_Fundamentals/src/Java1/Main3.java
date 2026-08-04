package Java1;

import java.util.Scanner;

public class Main3 {
    private static int playWithOperators (int choice, int a, int b) {
        if (choice == 1) return (a + b);
        else if (choice == 2) return (a - b);
        else if (choice == 3) return a * b;
        else if (choice == 4) return a / b;
        else if (choice == 5) return a % b;

        return 0;
    }

    public static void main () {
        Scanner scan = new Scanner(System.in);

        System.out.println("=================================================================================");
        System.out.println("Pick your Choice: ");
        System.out.println("1. Plus");
        System.out.println("2. Minus");
        System.out.println("3. Times");
        System.out.println("4. Divide");
        System.out.println("5. Modulo");
        System.out.print(">> ");

        int choices = scan.nextInt();
        System.out.print("Pick your first Number: ");

        int a = scan.nextInt();
        System.out.print("Pick your second Number: ");
        int b = scan.nextInt();

        if ( playWithOperators(choices, a, b) == 0) {
            System.exit(0);
            System.out.println("End of Program");
        } else {
            System.out.println("Here is your Number: " + playWithOperators(choices, a, b));
        }

    }
}
