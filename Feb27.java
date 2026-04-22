// import java.util.*;
// public class Feb27 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int row=sc.nextInt();    
//         int col=sc.nextInt();
//         int[][] arr=new int[row][col];
//         for(int r=0;r<row;r++)
//         {
//             for(int c=0;c<col;c++)
//             {
//                 arr[r][c]=sc.nextInt();
//             }
//         }
//         int upper_sum=0;    
//         int lower_sum=0;    
//         for(int r=0;r<row;r++)
//         {
//             for(int c=r;c<col;c++)
//             {
//                 upper_sum+=arr[r][c];
//             }
//             for(int c=0;c<=r;c++)
//             {
//                 lower_sum+=arr[r][c];
//             }
//         }   
//         System.out.println(upper_sum);
//         System.out.println(lower_sum);
//     }    
// }

// import java.util.*;
// public class Feb27 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int row=sc.nextInt();    
//         int col=sc.nextInt();
//         int[][] arr=new int[row][col];
//         for(int r=0;r<row;r++)
//         {
//             for(int c=0;c<col;c++)
//             {
//                 arr[r][c]=sc.nextInt();
//             }
//         }
//         // Leetcode --> 766   // Toeplitz matrix
//         boolean isTop=true;
//         for(int r=0;r<row-1;r++)
//         {
//             for(int c=0;c<col-1;c++)
//             {
//                 if(arr[r][c]!=arr[r+1][c+1])
//                 {
//                     isTop=false;
//                     break;
//                 }
//             }
//             if(!isTop)
//             {
//                 break;
//             }
//         }
//         System.out.println((isTop)?"Toeplitz Matrix":"Not");
//     }    
// }

import java.util.*;
public class Feb27 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt();    
        int col=sc.nextInt();
        int[][] arr=new int[row][col];
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
                arr[r][c]=sc.nextInt();
            }
        }
        /*
        // 90` rotation of matrix   --> Transpose of Matrix 
        for(int r=0;r<row;r++)
        {
            for(int c=r+1;c<col;c++)
            {
                int temp=arr[r][c];
                arr[r][c]=arr[c][r];
                arr[c][r]=temp;
            }
        }
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
               System.out.print(arr[r][c]+" ");
            }
            System.out.println();
        }
        */
        for(int c=0;c<col;c++)
        {
            System.out.print(arr[0][c]+" ");
        }
        for(int r=1;r<row;r++)
        {
            System.out.print(arr[r][col-1]+" ");
        }
        for(int c=col-2;c>=0;c--)
        {
            System.out.print(arr[row-1][c]+" ");
        }
        for(int r=row-2;r>=1;r--)
        {
            System.out.print(arr[r][0]+" ");
        }
    }    
}
