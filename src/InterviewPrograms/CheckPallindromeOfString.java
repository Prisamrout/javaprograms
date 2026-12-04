package InterviewPrograms;

public class CheckPallindromeOfString {
    public static void main(String[] args) {
        String s1 = "MOM";
        String s2 = " ";
        for(int i=s1.length()-1;i>=0;i--)
        {
            char ch=s1.charAt(i);
            s2=s2+ch;

        }
        System.out.println(s2);
        if(s1==s1)
        {
            System.out.println("pallindrome");
        }
       else
        {
            System.out.println("not pallindrome");
        }
    }
}