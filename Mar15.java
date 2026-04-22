// import java.util.*;
// class Mar15 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int m=sc.nextInt();
//         int[] arr1=new int[n+m];
//         int[] arr2=new int[m];
//         for(int i=0;i<n;i++)
//         {
//             arr1[i]=sc.nextInt();
//         }
//         for(int j=0;j<m;j++)
//         {
//             arr2[j]=sc.nextInt();
//         }
//         sc.close();
//         int i=n-1;
//         int j=m-1;
//         int k=n+m-1;
//         while(i>=0 && j>=0)
//         {
//             if(arr1[i]>arr2[j])
//             {
//                 arr1[k]=arr1[i];
//                 k--;
//                 i--;
//             }
//             else
//             {
//                 arr1[k]=arr2[j];
//                 k--;
//                 j--;
//             }
//         }
//         while(j>=0)
//         {
//             arr1[k]=arr2[j];
//             k--;
//             j--;
//         }
// -----------------------------------------------------------------------------------------------
//         // Merge two sorted array Leetcode-->88
//------------------------------------------------------------------------------------------------
//         for(int ind=0;ind<m+n;ind++)
//         {
//             System.out.print(arr1[ind]+" ");
//         }
//     }
// }

// import java.util.*;
// class Mar15 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
//         sc.close();
//         // Find all subarrays in an array<------------------>DOUBT<-------------------->
//         // Find max subarray sum
//            for(int i=0;i<n;i++)
//            {
    //             System.out.println(i+" th iteration :");
    //             for(int j=i;j<n;j++)
    //             {
    //                 for(int k=i;k<=j;k++)
    //                 {
    //                     Sysetm.out.print(arr[k]+" ");
    //                 }
    //                 Syetm.out.println();
    //             }
//            }
//     }
// }

// import java.util.*;
// class Mar15 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
//         sc.close();
//         // Kadanes Algorithm 
//         int sum=0;
//         int max=Integer.MIN_VALUE;
//         for(int i=0;i<n;i++)
//         {
//             sum+=arr[i];
//             if(sum>max)
//             {
//                 max=sum;
//             }
//             if(sum<0)
//             {
//                 sum=0;
//             }
//         }
//         System.out.println(max);
//     }
// }

import java.util.*;
class Mar15 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        sc.close();
        //Sliding Window Algorithm
    }
}
