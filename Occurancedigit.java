public class Occurancedigit {
        public static void main(String[] args) {
        int num = 13348347;
        int count = 0;
        while (num > 0){
            int rem =  num % 10;
            if(rem == 3){
                count++;
            }
            num /= 10;
        }
        System.out.println( count);
    }
}
