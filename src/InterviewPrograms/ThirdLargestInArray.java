package InterviewPrograms;

public class ThirdLargestInArray {
    public static void main(String[] args) {
        int arr[] = {23, 0, 12, 15, 96, 109, 76};
        int big = 0;
        int sbig = 0;
        int tbig = 0;

        for (int i = 0; i <= arr.length - 1; i++) {
            if (big < arr[i]) {
                tbig = sbig;
                sbig = big;
                big = arr[i];
            } else if (sbig < arr[i]) {
                tbig = sbig;
                sbig = arr[i];
            } else if (tbig < arr[i]) {
                tbig = arr[i];
            }

        }
        System.out.println(big);
        System.out.println(sbig);
        System.out.println(tbig);
    }
}