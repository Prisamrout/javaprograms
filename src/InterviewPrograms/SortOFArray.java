package InterviewPrograms;

import java.util.Arrays;

public class SortOFArray {
    public static void main(String[] args) {
        int arr[] = {45, 0, 2, 8, 78, 100};
        for (int i = 0; i <= arr.length - 1; i++) {
            for (int j = i + 1; j <= arr.length - 1; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }


        }
        //To print the contents of the array in a readable format,
        // Java provides a utility method in the java.util.Arrays class:

        System.out.println(Arrays.toString(arr));
    }
}