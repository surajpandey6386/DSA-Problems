
import java.util.Scanner;

public class Largestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter a num :");
        int a =  sc.nextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.println(" enter another num :");
        int b =  sc2.nextInt();
        if (a>b) {
            System.out.println(a+ "  is greater than  " + b);
        }
        else{
            System.out.println(b+ "   is greater than  " + a);
        }
    }
}
