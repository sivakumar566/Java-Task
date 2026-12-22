import java.util.Scanner;

public class Panlindrome {
    public static void  main (String[]args){
        int num, reverse=0,temp;
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        num = sc.nextInt();
        temp = num;
        while (temp>0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit
            
        }        
    }
}
