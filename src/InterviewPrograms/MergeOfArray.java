package InterviewPrograms;

public class MergeOfArray {
    public static void main(String[] args) {
        int a[] = {23, 0, 12, 15, 96, 109, 76};
        int b[] = {76, 90, 34, 23, 0, 2};
        int c[] = new int[a.length + b.length];
        for (int i = 0; i <= a.length - 1; i++) {
            c[i] = a[i];
        }
        for (int j = 0; j <= b.length - 1; j++) {
            c[a.length + j] = b[j];
        }
        for (int k = 0; k <= c.length - 1; k++) {
            System.out.print(c[k]+" ");
        }
    }

}