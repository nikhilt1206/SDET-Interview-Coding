package NumberPrograms;

import java.util.Scanner;

public class CheckEvenOddOptimized {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        sc.nextLine();
        System.out.println(num + (num%2==0 ? " is Even." : " is Odd."));
    }
}
