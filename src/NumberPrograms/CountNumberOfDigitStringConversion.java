package NumberPrograms;

public class CountNumberOfDigitStringConversion {
    public static void main(String[] args){
        int num = 12345;
        String str = String.valueOf(num);
        int count = str.length();
        System.out.println("Number of Digits: "+count);
    }
}
