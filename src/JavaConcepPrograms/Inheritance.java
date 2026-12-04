package JavaConcepPrograms;
class A
{
    public void run()
    {
        System.out.println("in run");
    }

}
class B extends A {
    public void wish() {
        System.out.println("in wish");
    }
}
class C extends B
{
    public void disply() {
        System.out.println("in display");

}
}

public class Inheritance {
    public static void main(String[] args) {
        C c1=new C();
        c1.disply();
        c1.run();
        c1.wish();
    }
}
