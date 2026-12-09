// Kunal is allowed to go out with his friends only on the even days of a given month. Write a program to count the number of days he can go out in the month of August.
public class CountDaysInAugMonth {
    public static void main(String[] args) {
        int count = 0;
        int day = 1;
        while(day <= 31){
            if(day % 2 == 0){
                count++;
            }
            day++;
        }
        System.out.println("total no. of days when kunal goes out is : " + count + " days");
    }
}
