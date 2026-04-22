// //import java.util.*;
// public class Mar22 
// {
//     public static void main(String[] args) 
//     {
//         //Scanner sc=new Scanner(System.in);
//         int[] arr={6,3,5,1,12};
//         //sc.close();
//         int n=4;
//         for(int i=1;i<=n;i++)
//         {
//             int min=Integer.MAX_VALUE;
//             int max=Integer.MIN_VALUE;
//             for(int j=0;j<=arr.length-i;j++)
//             {
//                 min=Integer.MAX_VALUE;
//                 for(int k=j;k<j+i;k++)
//                 {
//                     if(arr[k]<min)
//                     {
//                         min=arr[k];
//                     }
//                 }
//                 if(min>max)
//                 {
//                     max=min;
//                 }
//             }
//             System.out.print(max+" ");
//         }
//     }
// }

//import java.util.*;
public class Mar22 
{
    public static void main(String[] args) 
    {
        //Scanner sc=new Scanner(System.in);
        int[] arr={3,5,1,2,3,4,1};
        //sc.close();
        int k=3;-------------->DOUBT
        for(int i=1;i<=arr.length;i++)
        {
            for(int j=0;j<=arr.length-i;j++)
            {
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
    }
}
