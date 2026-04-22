import java.util.*;
public class Mar1 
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
        sc.close();
        int left_c=0;
        int right_c=col-1;
        int top_r=0;
        int bottom_r=row-1;
        while(top_r<=bottom_r && right_c<=left_c)
        {
            for(int c=left_c;c<=right_c;c++)
            {
                System.out.print(arr[top_r][c]+" ");
            }
            top_r++;
        }
    }
}
