
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        int fact = 1;

        if (n < 0) {
            System.out.println("Undefined");
        } else {
            while (n > 1) {
                fact = fact * n;
                n--;
            }

            System.out.println(fact);
        }

        sc.close();
    }
}
