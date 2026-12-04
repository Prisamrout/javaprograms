package JavaConcepPrograms;
//Stati mebers try to access Nonstatic memebers
public class StaticAndNonStaticPrograms {
    String empName;
    static String flowername="rose";
    public void run(){
        System.out.println("hello");
        System.out.println(flowername);
        wish();
    }
    //nonStatic mebers try to access static memebers
    public static void wish()
    {
        System.out.println("hi");
    }


    public static void main(String[] args) {
        StaticAndNonStaticPrograms sm=new StaticAndNonStaticPrograms();
        sm.run();
        System.out.println(sm.empName="priti");

    }
}