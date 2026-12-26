package NumberPrograms;

public class CountNumberOfDigitsUsingLogarithm {
    public static void main(String[] args){
        int num =12345;
        int count = (int) Math.log10(num)+1;
        System.out.println("Number of Digits : "+count);
    }
}
