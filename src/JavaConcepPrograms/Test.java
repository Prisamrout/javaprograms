package JavaConcepPrograms;
interface Water
{
    void run();
        }
interface Sea extends Water
 {
     void wish();
 }
 class seabeach implements Sea
 {
     @Override
     public void run() {
            System.out.println("in run");
     }
     @Override
     public void wish() {
            System.out.println("in wish");
     }
 }

public class Test {
    public static void main(String[] args) {
        seabeach s1=new seabeach();
        s1.run();
        s1.wish();
    }
}
