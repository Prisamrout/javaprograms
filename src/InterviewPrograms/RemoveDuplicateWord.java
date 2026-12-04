package InterviewPrograms;

public class RemoveDuplicateWord {
    public static void main(String[] args) {
        String s1 = "mom is mom dood dood";
        String[] s2 = s1.split(" ");
        String s3 = " ";
        for (int i = 0; i <= s2.length - 1; i++) {
            int j = 0;
            for (j = 0; j < i; j++) {
                if (s2[i].equals(s2[j])){
                    break;
                }
            }
            if (j == i) {
                s3 = s3 + s2[i];
            }
        }
        System.out.println(s3);
    }
}