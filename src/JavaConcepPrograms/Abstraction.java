package JavaConcepPrograms;

abstract class Employee
{
    abstract public void wish();
    public void run()
    {
        System.out.println("in run");
    }

}
class Employee2 extends Employee
{
    public void wish()
    {
        System.out.println("hi you");
    }
    public void run()
    {
        System.out.println("hello");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Employee2 e2=new Employee2();
        e2.run();
        e2.wish();
    }
}
