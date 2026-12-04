package InterviewPrograms;

public class CountVowelsInAstringAndPrint {
    public static void main(String[] args) {
        String s1 = "fruity delicious";
        int acount = 0;
        int ecount = 0;
        int icount = 0;
        int ocount = 0;
        int ucount = 0;

        for (int i = 0; i <= s1.length() - 1; i++) {
            char ch = s1.charAt(i);
            if (ch == 'a') {
                acount++;
            }
            if (ch == 'e') {
                ecount++;
            }
            if (ch == 'i') {
                icount++;
            }
            if (ch == 'o') {
                ocount++;
            }
            if (ch == 'u') {
                ucount++;
            }

        }
        System.out.println(" a "+acount);
        System.out.println("e"+ecount);
        System.out.println("i"+icount);
        System.out.println("o"+ocount);
        System.out.println("u"+ucount);
    } }