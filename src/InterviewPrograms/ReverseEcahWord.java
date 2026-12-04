package InterviewPrograms;

public class ReverseEcahWord {
    public static void main(String[] args) {
        String s="Ridhi is good girl";
        String s1[]=s.split(" ");
        for(int i=0;i<=s1.length-1;i++)
        {
            String val=s1[i];
            String rev=" ";
            for(int j=val.length()-1;j>=0;j--)
            {
                rev=rev+val.charAt(j);
            }
            System.out.print(rev+" ");
        }
    }
}
