import java.util.*;
public class Feb25 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        //2D Array
        //--->Storing Large Elements
        //--->Continuous
        int row=sc.nextInt();
        int col=sc.nextInt();
        int[][] arr1=new int[row][col];
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
                arr1[r][c]=sc.nextInt();
            }
        }
        // int[][] arr2=new int[row][col];
        // for(int r=0;r<row;r++)
        // {
        //     for(int c=0;c<col;c++)
        //     {
        //         arr2[r][c]=sc.nextInt();
        //     }
        // }
        sc.close();
        // //Row Sum
        // for(int r=0;r<row;r++)
        // {
        //     int row_sum=0;
        //     for(int c=0;c<col;c++)
        //     {
        //         row_sum+=arr[r][c];
        //     }
        //     System.out.println(r+"th row sum : "+row_sum);
        // }
        // //Col Sum
        // for(int c=0;c<col;c++)
        // {
        //     int col_sum=0;
        //     for(int r=0;r<row;r++)
        //     {
        //         col_sum+=arr[r][c];
        //     }
        //     System.out.println(c+"th col sum : "+col_sum);
        // }
        //Get 2 Matrix from user and find sum of 2 matrix  also find the row sum of each matrix
        // if(row==col)
        // {
        //     for(int r=0;r<row;r++)
        //     {
        //         int row_sum1=0;
        //         int row_sum2=0;
        //         for(int c=0;c<col;c++)
        //         {
        //             row_sum1+=arr1[r][c];
        //             row_sum2+=arr2[r][c];
        //             arr1[r][c]+=arr2[r][c];
        //         }
        //         System.out.println(r+"th row sum of 1st matrix "+row_sum1);
        //         System.out.println(r+"th row sum of 2nd matrix "+row_sum2);
        //     }
        //     for(int r=0;r<row;r++)
        //     {
        //         for(int c=0;c<col;c++)
        //         {
        //             System.out.print(arr1[r][c]+" ");
        //         }
        //         System.out.println();
        //     }
        // }
        /*  
        if(row==col)
        {
            int primary_sum=0;
            int secondary_sum=0;  
            // Primary Diagonal Sum && Secondary Diagonal Sum----->LeetCode-1572
            for(int ind=0;ind<row;ind++)
            {
                primary_sum+=arr1[ind][ind];
                secondary_sum+=arr1[ind][col-ind-1];
            }
            System.out.println("Primary Diagonal Sum : "+primary_sum);
            System.out.println("Secondary Diagonal Sum : "+secondary_sum);
        } 
        */
        // Identiity Matrix
        // boolean isIdentity=true;;
        // for(int r=0;r<row;r++)
        // {
        //     for(int c=0;c<col;c++)
        //     {
        //         if(r==c && arr1[r][c]!=1 || r!=c && arr1[r][c]!=0)
        //         {
        //             isIdentity=false;
        //             break;
        //         }
        //     }
        //     if(!isIdentity)
        //     {
        //         break;
        //     }
        // }
        // System.out.print((isIdentity)?"Identity Matrix":"Not Identity Matrix");
        //Sparse Matrix
        
    }
}
