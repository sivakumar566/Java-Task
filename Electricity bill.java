import java.util.Scanner;
class Electricitybill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int units = sc.nextInt();
        double bill = 50;
        if (units <= 100)
            bill = bill + units * 2;
        else if (units <= 200)
            bill = bill + 100 * 2 + (units - 100) * 3;
        else
            bill = bill + 200 + 300 + (units - 200) * 5;
        System.out.println("Customer Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: " + bill);
    }
}