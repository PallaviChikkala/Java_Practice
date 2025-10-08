import java.util.*;
abstract class Employee 
{
    abstract void calculateBonus();

    void showDetails()
    {
        System.out.println("--------Employee Details--------");
    }
}
class Manager extends Employee
{
    double basicSalary1;
    Manager(double basicSalary1)
    {
        this.basicSalary1 = basicSalary1;
    }

    @Override
    void calculateBonus()
    {
        System.out.println("Manager bonus : "+((2.0/10)*basicSalary1));
    }
}
class Developer extends Employee
{
    double basicSalary2;
    Developer(double basicSalary2)
    {
        this.basicSalary2 = basicSalary2;
    }
    @Override
    void calculateBonus()
    {
        System.out.println("Developer bonus : "+((1.0/10)*basicSalary2));
    }
}
class Intern extends Employee
{
    double stipend;
    Intern(double stipend)
    {
        this.stipend = stipend;
    }

    @Override
    void calculateBonus()
    {
        System.out.println("Intern bonus : "+((5.0/100)*stipend));
    }
}
public class Abstract7
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Manager m = new Manager(0);
        Developer d = new Developer(0);
        Intern i = new Intern(0);
        System.out.println("Enter manager salary : ");
        m.basicSalary1 = sc.nextDouble();
        System.out.println("Enter developer salary : ");
        d.basicSalary2 = sc.nextDouble();
        System.out.println("Enter intern stipend : ");
        i.stipend = sc.nextDouble();

        m.showDetails();
        m.calculateBonus();

        d.showDetails();
        d.calculateBonus();

        i.showDetails();
        i.calculateBonus();

        sc.close();
    }
}