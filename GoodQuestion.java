
import java.util.Scanner;

// Write a program to print the sum of negative
//  numbers, sum of positive even numbers
//  and the sum of positive odd numbers from a 
// list of numbers (N) entered by the user. 
// The list terminates when the user enters a zero.

public class GoodQuestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Negative_sum = 0;
        int Even_Positive_sum = 0;
        int Odd_Positive_sum = 0;
        while(true){
            System.out.println("enter a number :");
            int num = sc.nextInt();
            if(num < 0){
                Negative_sum += num;
            }if(num > 0){
                if(num % 2 == 0){
                    Even_Positive_sum += num;
                }else{
                    Odd_Positive_sum += num;
                }
            }if(num == 0){
                System.out.println("negative sum = " + Negative_sum);
                System.out.println("even sum = " + Even_Positive_sum);
                System.out.println("odd sum = " + Odd_Positive_sum);
                break;
            }
        }
         
    }
}
