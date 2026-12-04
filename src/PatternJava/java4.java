package PatternJava;
/*

A
BA
CBA
DCBA
EDCBA


*/
public class java4 {

        public static void main(String[] args) {
            char ch = 'A';
            for (int i = 1; i <= 5; i++) {
                for (int j = i; j>=1;j--) {
                    System.out.print((char)(ch + j-1));
                }
                System.out.println();

            }
        }

    }




