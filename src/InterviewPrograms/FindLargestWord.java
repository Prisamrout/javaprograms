package InterviewPrograms;

public class FindLargestWord {
        public static void main(String[] args) {
            String s1 = "pritipriya ia a girl" + " "; // add space at end
            String word = "";
            String longword = "";
            int longlen = 0;

            for (int i = 0; i < s1.length(); i++) {
                char ch = s1.charAt(i);
                if (ch == ' ') {
                    int wordlen = word.length();
                    if (wordlen > longlen) {
                        longlen = wordlen;
                        longword = word;
                    }
                    word = ""; // reset for next word
                } else {
                    word = word + ch;
                }
            }

            System.out.println("Largest word: " + longword);
            System.out.println("Length: " + longlen);
        }
    }
