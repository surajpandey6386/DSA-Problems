
import java.util.Scanner;

public class LargestFromNinputsAfterPressZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = 0;
        while (true) { 
            System.out.println("Enter a number: ");
            int num = sc.nextInt();
            if(num > max){
                max = num;
            }
            if(num == 0){
                System.out.println("the largest number is : " + max);
            }
        }
    }
}

