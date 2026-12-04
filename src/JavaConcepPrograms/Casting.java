package JavaConcepPrograms;

class D
{
    public void run()
    {
        System.out.println("in run");
    }
}

class E extends D
{
    public  void wish()
    {
        System.out.println("on wish");
    }
}
public class Casting {
    public static void main(String[] args) {
        A a1=new B();
        a1.run();
        B b1=(B)a1;
        b1.wish();
        b1.run();

    }
}
