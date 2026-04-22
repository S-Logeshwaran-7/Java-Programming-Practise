/* 
// You are using Java
import java.util.*;
class Triangle
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        char ch=sc.next().charAt(0);
        for(int row=1;row<=N;row++)
        {
            for(int col=1;col<=N;col++)
            {
                if(row+col<=N)
                System.out.print("  ");
                else
                {
                    System.out.print(ch+" ");  
                }
            }
            ch++;
            System.out.println();
        }
        sc.close();
    }
}
*/    
import java.util.*;
class Triangle
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        char ch=sc.next().charAt(0);
        for(int row=1;row<=N;row++)
        {
            for(int col=1;col<=2*N-1;col++)
            {
                if(row+col<=N)
                System.out.print("* ");
                else
                {
                    System.out.print("  ");  
                }
            }
            System.out.println();
        }
        sc.close();
    }
}        