package NumberPrograms;

public class SumOfDigitsUsingRecursion {
    public static void main(String[] args){
        int num = 12345;
        System.out.println("Sum of Digits : "+ sumOfDigits(num));
    }

    private static int sumOfDigits(int num) {
        if(num == 0){
            return 0;
        }
        return (num%10)+sumOfDigits(num/10);
    }
}
