/*import java.util.*;
public class Practise 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int i;
        for(i=1;i<=N;i*=2);
        i=i/2;
        System.out.println((N-i)*2+1);
    }    
}
*/


import java.util.*;
public class Practise
{
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
       int N=sc.nextInt();
       for(int row=1;row<=N;row++)
       {
        for(int col=1;col<=row;col++)
        {
            System.out.print("* ");
        }
        System.out.println("");
       } 

       for(int row=1;row<=N;row++)
       {
        for(int col=row;col<N;col++)
        {
            System.out.print("* ");
        }
        System.out.println("");
       } 
       
    }   
}
