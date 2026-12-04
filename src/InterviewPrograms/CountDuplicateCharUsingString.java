package InterviewPrograms;

public class CountDuplicateCharUsingString {
    public static void main(String[] args) {
        String s1 = "Laptop";
        char[] s2=s1.toCharArray();
        for(int i=0;i<=s2.length-1;i++)
        {
            int count=1;
            for(int j=i+1;j<=s2.length-1;j++)
            {
                if(s2[i]==(s2[j]))
                {
                    count++;
                    s2[j]='0';
                }
            }
            if(count>1 && s2[i]!='0')
            {
                System.out.println(s2[i]+"-----------"+count);
            }
        }
    }
}
