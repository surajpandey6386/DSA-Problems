
import java.util.Scanner;

public class TakeUntillZeroPressAndSum {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int sum = 0;
        while(true){
            System.out.println("enter a number:");
            int num = sc.nextInt();
            if(num == 0){
                System.out.println(sum);
                break;
            }
            sum += num;
        }
        System.out.println("Exit");
    }
}
