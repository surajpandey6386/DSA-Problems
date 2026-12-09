
import java.util.Scanner;

public class AverageOfNnumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double Avg = 0;
        int sum = 0;
        int count_num = 0;
        while (true) { 
            System.out.println("enter a nuber :");
            int n = sc.nextInt();
            if(n == 0){
                System.out.println(Avg);
                break;
            }
            count_num++;
            sum += n;
            Avg = (double) sum / count_num;
        }
       
    }
}
