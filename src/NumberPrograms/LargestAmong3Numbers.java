package NumberPrograms;

public class LargestAmong3Numbers {
    public static void main(String[] args){
        int a = 10;
        int b = 23;
        int c = 20;
        if(a>=b && a>=c){
            System.out.print(a+" is Largest number.");
        }
        else if(b>=a && b>=c){
            System.out.print(b+" is Largest number.");
        }
        else{
            System.out.print(c+" is Largest number.");
        }
    }
}

