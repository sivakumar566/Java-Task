import java.util.Scanner;
class BankLoan {
    private String name;
    private int age;
    private int cibil;
    private double salary;
     Applicant(String name, int age,int cibil, double salary) {
        this.name = name;
        this.age = age;
        this.cibil = cibil;
        this.salary = salary;
    }
    public String getName() {
        return name;
    
    public int getAge() {
        return age;
    }
    public int getCibil() {
        return cibil;
    }
    public double getSalary() {
        return salary;
    }
}
class Loan extends Applicant {
    Loan(String name, int age,
         int cibil, double salary) {

        super(name, age, cibil, salary);
    }
    void checkEligibility() {
        int status = 0;
        if (getAge() < 21)
            status = 1;
        else if (getCibil() < 700)
            status = 2;
        else if (getSalary() < 15000)
            status = 3;
        else
            status = 4;
        System.out.println("\n--- Loan Details ---");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("CIBIL Score: " + getCibil());
        System.out.println("Salary: " + getSalary());
