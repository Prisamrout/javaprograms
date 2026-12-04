package PatternJava;

public class java3 {
    /*
E
DE
CDE
BCDE
ABCDE

*/

        public static void main(String[] args) {
            char ch = 'A';
            for (int i = 5; i >= 1; i--) {
                for (int j = i; j <= 5; j++) {
                    System.out.print((char)(ch + j-1));
                }
                System.out.println();

            }
        }

    }


