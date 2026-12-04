package InterviewPrograms;

public class Program1 {
    public static void main(String[] args) {
        int arr[]={1,0,2,0,3,0,4,0,5};
        int n=0;
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]!=0)
            {
                arr[n]=arr[i];
                n++;
            }
        }
        while(n<arr.length)
        {
            arr[n]=0;
            n++;
        }
        for(int j=0;j<arr.length;j++)
        {
            System.out.print(arr[j]+" ");
        }
    }
}
