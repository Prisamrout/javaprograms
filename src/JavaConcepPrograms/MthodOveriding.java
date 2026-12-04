package JavaConcepPrograms;

class shape{
    public void run()
    {
        System.out.println("hi");
    }
}
class rectangle extends shape
{
    public void run()
    {
        System.out.println("heeloo");
    }
}

public class MthodOveriding {
    public static void main(String[] args) {
        rectangle e1=new rectangle();
        e1.run();

    }

}
