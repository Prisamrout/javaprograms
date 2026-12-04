package PatternJava;
/*
A
A B
A B C
A B C D
A B C D E
A B C D E F
*/

public class java2 {
    public static void main(String[] args) {
        char ch = 'A';
        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((char)(ch + j) + " ");
            }
            System.out.println();

        }
    }

}


