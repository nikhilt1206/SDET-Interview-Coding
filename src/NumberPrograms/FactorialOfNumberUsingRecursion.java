package NumberPrograms;

public class FactorialOfNumberUsingRecursion {
    public static void main(String[] args){
        int num = 5;
        int result = factorialOfNumber(num);
        System.out.println("Factorial of "+num+" is : "+result);
    }

    private static int factorialOfNumber(int num) {
        if(num==0 || num==1){
            return 1;
        }
        else{
            return num * factorialOfNumber(num-1);
        }
    }
}
