package InterviewPrograms;

import java.util.Arrays;

public class RotateNthPosition {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int n=2;//Number position to rotate
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        System.out.println("Rotaed array  "+ Arrays.toString(arr));
    }
}
