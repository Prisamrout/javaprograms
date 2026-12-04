package JavaConcepPrograms;

public class MethodOverloading {
    public static void run(int i,int j)
    {
        System.out.println(i+j);
    }
    public static void run(double j,int i)
    {
        System.out.println(i+j);
    }
    public static  void run(int j,int i,int k)
    {
        System.out.println(i+j+k);
    }
    public static void main(String[] args) {
        run(80,90);
        run(90.8,89);
        run(10,20,30);

    }
}
