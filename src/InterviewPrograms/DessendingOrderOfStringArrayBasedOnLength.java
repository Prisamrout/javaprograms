package InterviewPrograms;

public class DessendingOrderOfStringArrayBasedOnLength {

        public static void main(String[] args) {
            String[] s1 = {"pink", "priti", "samalo", "orange", "mom"};
            for (int i = 0; i < s1.length - 1; i++) {
                for (int j = 0; j < s1.length - 1 - i; j++) {
                    if (s1[j].length() < s1[j + 1].length()) {

                        String temp = s1[j];
                        s1[j] = s1[j + 1];
                        s1[j + 1] = temp;
                    }
                }
            }
            for (int i = 0; i <= s1.length - 1; i++) {
                System.out.println(s1[i]);
            }

        }
    }
