package InterviewPrograms;

public class BiggestNumberInArray {
    public static void main(String[] args) {
        int arr[]={23,0,12,15,76,109,76};
        int big=0;
        for(int i=0;i<=arr.length-1;i++)
        {
            if(big<arr[i])
            {
                big=arr[i];
            }
        }
        System.out.println(big);

    }
}