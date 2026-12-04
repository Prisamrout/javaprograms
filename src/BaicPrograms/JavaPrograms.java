package BaicPrograms;

public class JavaPrograms {
    public static void main(String[] args) {
        //NumberIseventOrNot(91);
        //SwapUsingThridVaribale(78,90);
        //SwapWithoutUsingThridVaribale(86,89);
//        int result=SumofDivisibleBy5Between1To50();
//        System.out.println(result);
//        int result=ProductfDivisibleBy2Between1To20();
//        System.out.println(result);
        //PrintIntChar();
        // PrintIntChar2(10,'I');
        //digit(1);
        //digit2(10);
        // System.out.println(Sum(456));
        // Print1();
        //Print2();
        //  Pallindrome(032);
        //armstrong(345);
        //perfect(29);
       // prime(3);
       // prime2();
        fibbonacci();

    }

    public static void NumberIseventOrNot(int i) {
        if (i % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("not even");
        }
    }

    public static void SwapUsingThridVaribale(int a, int b) {
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("value of a " + a);
        System.out.println("value of b " + b);
    }

    public static void SwapWithoutUsingThridVaribale(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("value of a " + a);
        System.out.println("value of b " + b);
    }

    public static int SumofDivisibleBy5Between1To50() {
        int sum = 0;
        for (int i = 5; i <= 50; i += 5) {
            sum = sum + i;
        }
        return sum;
    }

    public static int ProductfDivisibleBy2Between1To20() {
        int product = 1;
        for (int i = 2; i <= 10; i += 2) {
            product = product * i;
        }
        return product;
    }

    //print below
//    Z
//    X
//    V
//    T
//    R
    public static void PrintIntChar() {
        char ch = 'Z';
        for (int i = 1; i <= 5; i++) {
            System.out.println("" + ch);
            ch -= 2;
        }

    }

    //print below
//    I10
//    G15
//    E20
//    C25
//    A30
    public static void PrintIntChar2(int k, char ch) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("" + ch + "" + k);
            ch -= 2;
            k += 5;
        }

    }

    //Print 1 to 10 in while loop
    public static void digit(int i) {
        while (i <= 10) {
            System.out.println(i);
            i++;
        }

    }

    //Print 10 to 1 in while loop
    public static void digit2(int i) {
        while (i >= 0) {
            System.out.print(" " + i);
            i--;
        }

    }
    //WAP to sum of digit given in below 456

    public static int Sum(int n) {
        int sum = 0;
        while (n > 0) {
            int r = n % 10;
            sum = sum + r;
            n = n / 10;
        }
        return sum;
    }

    //WAP TO print
//    12345678
//    1234567
//    123456
//    1234
//    123
//    12
//    1
    public static void Print1() {
        int n = 12345678;
        while (n > 0) {
            System.out.println(n);
            n = n / 10;


        }

    }

    //WAP TO print
// input=457125
    //output
//    5
//    2
//    1
//    7
//    5
//    4
    public static void Print2() {
        int n = 457125;
        while (n > 0) {
            int r = n % 10;
            System.out.println(r);
            n = n / 10;


        }

    }

    //-----------WAP to pallindrome of a number
    public static int Pallindrome(int n) {
        int temp = n;
        int reverse = 0;
        while (n > 0) {
            int r = n % 10;
            reverse = reverse * 10 + r;
            n = n / 10;

        }

        if (temp == reverse) {
            System.out.println("pallindrome");
        } else {
            System.out.println("not pallindrome");
        }
        return reverse;
    }
    //WPA to check armstrong

    public static int armstrong(int n) {
        int temp = n;
        int sum = 0;
        while (n > 0) {
            int r = n % 10;
            sum = sum + r * r * r;
            n = n / 10;

        }

        if (temp == sum) {
            System.out.println("armstrong");
        } else {
            System.out.println("not armstrong");
        }
        return sum;
    }
    //WAP to check perfrect Number

    public static int perfect(int n) {
        int sum = 0;
        int temp = n;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }
            if (temp == sum) {
                System.out.println("perfrect");
            } else{
        System.out.println("not pefect");

        }
        return sum;
    }
    //WAP to check prime Number


    public static int prime(int n) {
       int count=0;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                count++;
                break;
            }
        }
        if (count==0) {
            System.out.println("prime");
        } else{
            System.out.println("not prime");

        }
        return count;
    }
    //WAP to check prime Number between 1 to 100


    public static void  prime2() {

        for (int i = 1; i <= 100; i++) {
            int count = 0;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                System.out.println(i);
            }
            }
    }
    //WAP to check fibbonacci series 10
    public static void fibbonacci() {
        int a=0;
        int b=1;
        int n=10;
        System.out.println(a);
        System.out.println(b);
        for(int i=1;i<=n-2;i++)
        {
            int c=a+b;
            System.out.println(c);
            a=b;
            b=c;
        }


    }
}