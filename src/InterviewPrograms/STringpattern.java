package InterviewPrograms;

public class STringpattern {
    public static void main(String[] args) {
        String s1 = "qspider";
        String s2 = " ";
        for (int i = 0; i<= s1.length() - 1; i++) {
            for(int j=0;j<=i;j++)
            {
                char ch=s1.charAt(j);
                System.out.print(ch);
            }
            System.out.println();
        }

        }
}
