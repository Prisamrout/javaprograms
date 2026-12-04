package InterviewPrograms;

public class AvoidDuplicateChar {
    public static void main(String[] args) {
        String s1 = "javaaaa";
        String s2 = " ";
        for (int i = 0; i <= s1.length() - 1; i++) {
            int count = 0;
            for (int j = i+1; j <=s1.length() - 1; j++) {
                if (s1.charAt(i) == s1.charAt(j)) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                s2 = s2 + s1.charAt(i);
            }
        }
        System.out.println(s2);
    } }