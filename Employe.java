import java.util.Scanner;
class Employe {
    int id;
    String name;
    int salary, bonus;
    void getDetails(int i, String n, int s, int b) {
        id = i;
        name = n;
        salary = s;
        bonus = b;
    }
    int calculateSalary() {
        return salary + bonus;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employe e = new Employe();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int salary = sc.nextInt();
        int bonus = sc.nextInt();
        e.getDetails(id, name, salary, bonus);
        e.display();
    }
}