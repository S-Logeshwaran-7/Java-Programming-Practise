/* 
//1st pattern on 5jan
import java.util.*;
public class practisepattern 
{
    public static void main(String[] args)  
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int copy=1;
        for(int row=1 ; row<=2*N-1 ; row++)
        {
            int  num=N;
            for(int col=1 ; col<=2*N-1 ; col++)
            {
                if(copy>col)
                {
                    System.out.print(num--+ " ");
                }
                else if(copy+col>N*2)
                {
                    System.out.print(++num+ " ");
                }  
                else
                {
                    System.out.print(num+ " ");
                }
            } 
            if(row<N) copy++;
            else copy--;   
            System.out.println(); 
        }
        sc.close();
    }    
}
*/

/*import java.util.*;
class practisepattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int odd=0;
        int even=0;
        for(int row=1;row<=N;row++)
        {
            int val=row;
            for(int col=1;col<=row;col++)
            {
                if(col%2==0)
                {
                    System.out.printf();
                }
                else
                {
                    System.out.printf();
                }
            }
            System.out.println();
        }
    }
}
*/    

/*
import java.util.*;
class practisepattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int temp=0;
        for(int i=1;i<=N+1;i=i*2)
        {
            if(N+1%i==0)
            {
                System.out.println("True");
            
            }
        }
        //System.out.print(temp);
    }
}
*/

import java.util.*;
class practisepattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int rev=0;
        int pv=1;
        for (int i = 9; i >=2 ; i--){
            if(N%i == 0 ){
                N=N/i;
                rev=rev+pv*i;
                pv=pv*10;
                i++;
                System.out.println(i);
            }
        }
        
        
    }
}    