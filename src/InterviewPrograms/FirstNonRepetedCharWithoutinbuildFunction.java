package InterviewPrograms;

public class FirstNonRepetedCharWithoutinbuildFunction {
    public static void main(String[] args) {
        String str="swiss";

        for(int i=0;i<=str.length()-1;i++)
        {
            int count=0;
            for(int j=0;j<=str.length()-1;j++)
            {
                if(str.charAt(i)==str.charAt(j))
                {
                    count++;
                }
            }
            if(count==1)
            {
                System.out.println("First non repetaed character is: "+str.charAt(i));
                break;
            }
        }

        }
    }

