package InterviewPrograms;

public class RemoveDuplicateChar {
        public static void main(String[] args) {
            String s1 = "Laptoppp";
            char[] ch=s1.toCharArray();
            String s3=" ";
            for(int i=0;i<=ch.length-1;i++)
            {
                int j=0;
                for(j=0;j<i;j++)
                {
                    if(ch[i]==ch[j])
                    {
                        break;
                    }

                }
                if(j==i)
                {
                    s3=s3+ch[i];
                }
            }
            System.out.println(s3);
}}
