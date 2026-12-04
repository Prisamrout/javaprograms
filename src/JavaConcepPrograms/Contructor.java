package JavaConcepPrograms;

public class Contructor {
    //DEAFULT Constructor
    String fname;

    public Contructor() {
        fname = "rose";
        System.out.println(fname);
    }
    public Contructor(String a) {
        fname = a;
        System.out.println(fname);
    }
    public static void main(String[] args) {
        Contructor c1=new Contructor();
        Contructor c2=new Contructor("Lilly");

    }
}