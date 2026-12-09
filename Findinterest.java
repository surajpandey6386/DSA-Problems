
import java.util.Scanner;

public class Findinterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter original amount :");
        int amount = sc.nextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.println("enter rate per year :");
        int rate = sc2.nextInt();
        Scanner sc3 = new Scanner(System.in);
        System.out.println("enter time in years :");
        int time = sc3.nextInt();
        sc.close();
        int simple_interest = (amount*rate*time) / 100;
        System.out.println("simple interest =  " + simple_interest);
    }
}
