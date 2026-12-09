
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first no. ");
        int first = sc.nextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.println("enter the second no. ");
        int second = sc2.nextInt();
        int sum = first + second;
        System.out.println("sum of  " +  first + "  and  " + second + " is  =  " + sum);

    }
}
