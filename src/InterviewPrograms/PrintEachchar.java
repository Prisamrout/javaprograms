package InterviewPrograms;

public class PrintEachchar {
    public static void main(String[] args) {
        String s1 = "java devloper";
        String s2 = " ";
        for (int i = 0; i <= s1.length() - 1; i++) {
            char ch = s1.charAt(i);
            System.out.println(ch);
        }
    }}