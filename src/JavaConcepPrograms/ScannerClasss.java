package JavaConcepPrograms;

import java.util.Scanner;

public class ScannerClasss {
public static void scannerone()
    {
        Scanner sc=new Scanner(System.in);
//        System.out.println("enter th digit");
//        int i=sc.nextInt();
//        System.out.println(i);
//        //----------
//        System.out.println("enter the name");
//        String name=sc.next();
//        System.out.println(name);
        //--------
//        System.out.println("enter full sentence");
//        String Fullname=sc.nextLine();
//        System.out.println(Fullname);
        //To read char from a string use next() with required int charat()
//        System.out.println("Read char");
//        char ch=sc.next().charAt(2);
//        System.out.println(ch);
        //Toread Single char from user we can use next(".") method of scanner class
        System.out.println("Read char");
        char ch=sc.next(".").charAt(0);
        System.out.println(ch);
    }

    public static void main(String[] args) {
        scannerone();
    }

}