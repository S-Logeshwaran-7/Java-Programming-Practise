import java.util.*;
public class jan22 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        sc.close();
        int n=8;
        int[] arr={1,2,3,4,5,6,7,8};
        int sum=20;
        int count=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]+arr[j]==sum)
                {
                    System.out.print("the array has 2 values whose sum is equal to "+sum);
                    count++;
                    return;
                }
            }
        }
        if(count==0)
        System.out.println("No");
        /* 
        System.out.println("Enter size of First Array:");
        int N = sc.nextInt();
        System.out.println("Enter size of Second Array:");
        int M = sc.nextInt();
        int[] arr1 = new int[N];
        int[] arr2 = new int[M];
        int[] merge = new int[M+N];
        System.out.println("Enter First Array elements:");
        for(int ind=0;ind<N;ind++)
        {
            arr1[ind]=sc.nextInt();
        }
        System.out.println("Enter Second Array elements:");
        for(int ind=0;ind<M;ind++)
        {
            arr2[ind]=sc.nextInt();
        }
        for(int ind=0;ind<N;ind++)
        {
            merge[ind]=arr1[ind];
        }
        for(int ind=0;ind<M;ind++)
        {
            merge[ind+N]=arr2[ind];
        }
        System.out.println("Merged Array:");
        for(int ind=0;ind<M+N;ind++)
        {
            System.out.print(merge[ind]+" ");
        }
        */
    }    
}
