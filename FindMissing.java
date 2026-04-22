import java.util.*;
public class FindMissing 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }    
        sc.close();
        int total=((n+1)*(n+2))/2;
        int arr_tot=0;
        for(int i=0;i<n;i++)
        {
            arr_tot+=arr[i];
        }
        System.out.print(total-arr_tot);
    }    
}
