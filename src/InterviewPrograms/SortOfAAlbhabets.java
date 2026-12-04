package InterviewPrograms;

public class SortOfAAlbhabets {
    public static void main(String[] args) {
        String s1 = "abcdefabgfsertuyoinjjnjk";
        char ch[] = s1.toCharArray();
        for (int i = 0; i <= ch.length - 1; i++) {
            for (int j = i + 1; j <= ch.length - 1; j ++) {
                if (ch[i] > ch[j]) {
                    char temp = ch[i];
                    ch[i] = ch[j];
                    ch[j] = temp;
                }
            }
        }
        System.out.println(new String(ch));
    }
}