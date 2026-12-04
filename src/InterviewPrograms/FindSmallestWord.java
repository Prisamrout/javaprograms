package InterviewPrograms;

public class FindSmallestWord {
    public static void main(String[] args) {
        String s1 = "pritipriya ia a girl" + " "; // add space at end
        String word = "";
        String smallword = "";
        int smalllen = s1.length(); // start with max possible length

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch == ' ') {
                int wordlen = word.length();
                if (wordlen < smalllen) {
                    smalllen = wordlen;
                    smallword = word;
                }
                word = ""; // reset for next word
            } else {
                word = word + ch;
            }
        }

        System.out.println("Smallest word: " + smallword);
        System.out.println("Length: " + smalllen);
    }
}
