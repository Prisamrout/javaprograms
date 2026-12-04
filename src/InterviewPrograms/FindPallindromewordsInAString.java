package InterviewPrograms;

public class FindPallindromewordsInAString {
    public static void main(String[] args) {
        String s1 = "malayalam is mom good dood";
        String[] words = s1.split(" ");
        for (String word : words) {
            if (isPalindrome(word)) {
                System.out.println(word);
            }
        }
    }

    private static boolean isPalindrome(String s3) {
       int i1=0;
       int i2=s3.length()-1;
       while(i2>i1)
       {
           if(s3.charAt(i2)!=s3.charAt(i1)){
               return false;
           }
           i1++;
           i2--;
       }
       return  true;
    }
}