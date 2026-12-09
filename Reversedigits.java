import java.util.Scanner;
public class Reversedigits {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enyter a number: ");
        int num = sc.nextInt();
        int result = 0;
        while (num > 0 ) {
            int rem = num % 10;
            result = (result * 10) + rem;
            num /= 10;
        }
        System.out.println(result);
    }
}
