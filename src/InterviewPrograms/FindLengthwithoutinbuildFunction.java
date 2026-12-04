package InterviewPrograms;

public class FindLengthwithoutinbuildFunction {
    public static void main(String[] args) {
        String s1 = "pritipriya";
        char[] ch = s1.toCharArray();
        int i1 = 0;

        for (char ch2 : ch) {
            i1++;
        }

        System.out.println("Length of the string is: " + i1);
    }
}
