package NumberPrograms;

public class ReverseNumberUsingStringBuilder {
    public static void main(String[] args){
        int num = 12345;
        StringBuilder sb = new StringBuilder(String.valueOf(num)).reverse();
        System.out.println(sb.toString());
    }
}
