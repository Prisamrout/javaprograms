package InterviewPrograms;

public class FirstRepeatedChrWithountInbuildFunction {
    public static void main(String[] args) {
        String str="swiss";

        for(int i=0;i<=str.length()-1;i++)
        {

            for(int j=i+1;j<=str.length()-1;j++)
            {
                if(str.charAt(i)==str.charAt(j))
                {
                    System.out.println("First repetaed character is: "+str.charAt(i));
                   return;
                }
            }
        }

    }
}

//return; is used to exit the method immediately.
//When a repeated character is found:
//
//Print the character.
//return; stops the main() method.
//The remaining loops are not executed.