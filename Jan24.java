import java.util.*;
public class Jan24 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt();    
        int col=sc.nextInt();  
        int[][] mArr=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                mArr[i][j]=sc.nextInt();
            }
        }  
        int max=0;
        int s_max=0;
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(mArr[i][j]%2==0)
                {
                    if(max<mArr[i][j])
                    {
                        s_max=max;
                        max=mArr[i][j];
                    }    
                }
            }
        }  
        System.out.println(s_max);
        System.out.println(max);
        sc.close();
    }
}