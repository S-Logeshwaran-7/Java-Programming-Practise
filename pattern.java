import java.util.*;
public class pattern 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int val=1;
        int val;
        for(int row=1 ; row <=N ; row++)
        {
            for(int col=1 ; col<= N*2-(row-1) ; col++)
            {
                if(row>col)
                {
                    System.out.print("");
                }
                else if(col <= N)
                {
                    System.out.printf("%2d",val++);
                }
                else
                {
                    System.out.printf("%2d",val++);
                }
            }
            System.out.println();
        }
    
    sc.close();
    }    
}
