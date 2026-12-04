package InterviewPrograms;

public class ReverseOnlyMidValue {
    public static void main(String[] args) {
        String s = "Ridhi good girl";
        String s1[] = s.split(" ");

        for (int i = 0; i <= s1.length - 1; i++) {
            int mid = s1.length / 2;
            String val = s1[i];
            if (s1.length % 2 != 0 && i == mid) {

                String rev = " ";
                for (int j = val.length() - 1; j >= 0; j--) {
                    rev = rev + val.charAt(j);

                }
                System.out.print(rev + " ");
            }
            else{
                System.out.println(val+" ");
            }
        }
    }
}