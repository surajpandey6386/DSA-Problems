import java.util.Scanner;

public class TableofAnumber {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println(" enter a number");
         int num = sc.nextInt();
         System.out.println("table of  " + num + " is  :");
         int i = 1;
         while (i <= 10) {
            System.out.println(num * i);
            i++;
         }
    }
   
}
