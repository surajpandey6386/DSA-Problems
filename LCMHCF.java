
import java.util.Scanner;

public class LCMHCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number : ");
        int num1  = sc.nextInt();
        Scanner sc1 = new Scanner(System.in);
        System.out.println("enter the second number : ");
        int num2 = sc1.nextInt();
        int a = num1;
        int b = num2;
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        int HCF = a;
        System.out.println(" HCF =  " + HCF);
        int LCM  = num1*num2 /  HCF;
        System.out.println("LCM =" + LCM);
    }
}
