package NumberPrograms;

public class ReverseNumber {
    public static void main(String[] args){
        int number = 1234;
        int lastDigit;
        int reversed=0;
        while(number!=0){
            lastDigit = number % 10;
            reversed = reversed *10 + lastDigit;
            number = number/10;
        }
        System.out.println(reversed);
    }
}
