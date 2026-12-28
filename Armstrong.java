import java.util.Scanner;
class Armstrong{
    static boolean isArmstrong(int number) {
        int temp = number;
        int sum = 0;
        int count = 0;
        int n = number;
        do {
            count++;
            n = n / 10;
        } while (n != 0);
        n = number;
        while (n > 0) {
            int digit = n % 10;
            sum = sum + (int)Math.pow(digit, count);
            n = n / 10;
        }
        return sum == temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (isArmstrong(number))
            System.out.println(number + " is an Armstrong Number");
        else
            System.out.println(number + " is Not an Armstrong Number");
    }
}

