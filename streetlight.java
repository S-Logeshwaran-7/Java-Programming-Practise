import java.util.*;
public class streetlight 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr=new int[N];
        for(int ind=0;ind<N;ind++)             // D O U B T
        {
            arr[ind]=sc.nextInt();
        }   
        int[] copy=new int[N+2];
        copy[0]=0;
        copy[N+1]=0;
        for(int ind=0;ind<N;ind++)
        {
            copy[ind+1]=arr[ind];
        }  
        for(int ind=0;ind<=N+1;ind++)
        {
            System.out.print(copy[ind]+" ");
        } 

        for(int ind=1;ind<N;ind++)
        {
            if(copy[ind-1]!=copy[ind+1])
            {
                copy[ind]=1;
            }
            else 
            {
                copy[ind]=0;
            }
            System.out.print(copy[ind]+" ");
       } */  
    }
}
