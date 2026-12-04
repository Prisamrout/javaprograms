package InterviewPrograms;

public class RemoveDuplicateInteger {
        public static void main(String[] args) {
            int[] i1 = {54, 90, 11, 11, 90, 54, 100};

            for (int i = 0; i <=i1.length-1; i++) {
                int j;
                for (j = 0; j < i; j++) {
                    if (i1[i] == i1[j]) {
                        break; // duplicate found
                    }
                }
                if (j == i) { // no duplicate before
                    System.out.print(i1[i] + " ");
                }
            }
        }
    }

