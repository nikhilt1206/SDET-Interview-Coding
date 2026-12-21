package NumberPrograms;

public class CheckNumberIsPositiveOrNegative {
    public static void main(String[] args){
        int num = 10;
        if(num > 0){
            System.out.println(num+" is Positive Number.");
        }
        else if(num < 0){
            System.out.println(num+" is Negative Number.");
        }
        else{
            System.out.println(num+" is Zero.");
        }
    }
}
