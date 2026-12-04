package InterviewPrograms;

public class FindCharDigitAndNumber {
    public static void main(String[] args) {
        String s1="a@#&)bh5674!0";
        String s2=" ";
        String s3=" ";
        String s4="";
        for(int i=0;i<=s1.length()-1;i++)
        {
            char ch=s1.charAt(i);
            if(Character.isDigit(ch))
            {
                s2=s2+ch;
            }
            else if(Character.isAlphabetic(ch))
            {
                s3=s3+ch;
            }
            else {
                s4=s4+ch;
            }

        }
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

    }
}
