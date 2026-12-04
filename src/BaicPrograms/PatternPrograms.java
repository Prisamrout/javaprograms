package BaicPrograms;

public class PatternPrograms {
    public static void main(String[] args) {
        //Program1();
        // Program2();
        // Program3();
        // Program4();
        // Program5();
        // Program6();
        // Program7();
        //Program8();
        //Program9();
        // Program10();
        //Program11();
        // Program12();
        //Program13();
        // Program14();
        //Program15();
        // Program16();
        //Program17();
        // Program18();
        //Program19();
        //Program20();
        //Program21();
        // Program22();
       // Program23();
      //  Program24();
        //Program25();
       // Program26();
        Program27();

    }

    public static void Program1() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }

    public static void Program2() {
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }

    public static void Program3() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 3) {
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();

        }
    }

    public static void Program4() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 3 || j == 3) {
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();

        }
    }

    public static void Program5() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 3 && j == 3) {
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();

        }
    }

    public static void Program6() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("&");
                }
            }
            System.out.println();

        }
    }

    public static void Program7() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void Program8() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void Program9() {
        int k = 1;
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(k++);
            }
            System.out.println();
        }
    }

    public static void Program10() {

        for (char i = 'A'; i <= 'C'; i++) {
            for (char j = 'A'; j <= 'C'; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void Program11() {

        for (char i = 'A'; i <= 'C'; i++) {
            for (char j = 'A'; j <= 'C'; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void Program12() {
        char ch = 'A';
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(ch++);
            }
            System.out.println();
        }
    }

    public static void Program13() {
        char ch = 'I';
        int k = 10;
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(ch + "" + k);
                ch--;
                k += 10;

            }

            System.out.println();
        }
    }

    public static void Program14() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program15() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i >= j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program16() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 3; j >= 1; j--) {
                if (i <= j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program17() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program18() {
        for (int i = 1; i <= 3; i++) {
            for (int j = 3; j >= 1; j--) {
                if (i >= j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program19() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i + j == 6) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    public static void Program20() {
        int k = 6;
        char ch = 'A';
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i >= j) {
                    System.out.print("" + k + "" + ch);
                    k--;
                    ch++;
                } else {
                    System.out.print(" ");
                }


            }
            System.out.println();
        }

    }

    //Pyramid
    public static void Program21() {
        int space = 3;
        int star = 1;
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }
            System.out.println();
            space--;
            star += 2;
        }
    }

    public static void Program22() {
        int space = 0;
        int star = 7;
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }
            System.out.println();
            space++;
            star -= 2;
        }
    }

    public static void Program23() {
        int space = 3;
        int star = 1;
        for (int i = 1; i <= 7; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }
            if (i <= 7 / 2) {
                space--;
                star += 2;
            } else {
                space++;
                star -= 2;
            }

            System.out.println();
        }
    }
    public static void Program24() {
        int space=0;
        int star=7;
        for (int i = 1; i <= 7; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }
            if(i<=7/2)
            {
                space++;
                star-=2;
            }
            else{

                space--;
                star+=2;
            }

            System.out.println();
        }
    }
    public static void Program25() {
        int space=4;
        int star=1;
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            for(int m=1;m<=star;m++){
                System.out.print("*");
            }
            if(i<=5/2)
            {
                space-=2;
                star++;
            }
            else{

                space+=2;
                star--;
            }
            System.out.println();

        }

    }
    public static void Program26() {
        int space=4;
        int star=1;
        char ch='A';
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= star; k++) {
                System.out.print(ch++);
            }
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            for(int m=1;m<=star;m++){
                System.out.print(ch++);
            }
            if(i<=5/2)
            {
                space-=2;
                star++;
            }
            else{

                space+=2;
                star--;
            }
            System.out.println();

        }

    }
    public static void Program27() {
        int space=4;
        int star=1;
        char ch='A';
        int l=1;
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= star; k++) {
                System.out.print(ch++);
            }
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            for(int m=1;m<=star;m++){
                System.out.print(l++);
            }
            if(i<=5/2)
            {
                space-=2;
                star++;
            }
            else{

                space+=2;
                star--;
            }
            System.out.println();

        }

    }
}