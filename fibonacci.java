
import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num :");
        int num = sc.nextInt();
        int a = 0;
        int b = 1;
        int count = 2;
        while (count <= num){
            int temp =  b;
            b = b + a;
            a = temp;
            count++;
        }
        System.out.println("the nth fibonacci number is : " + b);
    }
}
