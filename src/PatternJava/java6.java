package PatternJava;

public class java6 {
        /*
A B C D E
B C D E
C D E
D E
E


*/


    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j<=5;j++) {
                char ch='A';
                System.out.print((char)(ch -1+j)+" ");
            }
            System.out.println();


        }
    }

}

