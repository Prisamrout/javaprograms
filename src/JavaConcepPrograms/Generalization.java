package JavaConcepPrograms;
interface Car
{
    void start();
    void stop();
    void accelarate();
}
class BMW implements  Car
{
    public void start()
    {
        System.out.println("BMW Starts");
    }
    public void stop()
    {
        System.out.println("BMW stop");
    }
    public void accelarate()
    {
        System.out.println("BMW accelarate");
    }
}
class Audi implements  Car
{
    public void start()
    {
        System.out.println("Audi Starts");
    }
    public void stop()
    {
        System.out.println("Audi stop");
    }
    public void accelarate()
    {
        System.out.println("Audi accelarate");
    }
}
class Driver {

    public void drive(Car c1) {
        c1.start();
        c1.stop();
        c1.accelarate();
    }
}
public class Generalization {
    public static void main(String[] args) {
        Driver d1=new Driver();
        d1.drive(new Audi());
        d1.drive(new BMW());
    }
}
