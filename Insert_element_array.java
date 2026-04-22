/* 
import java.util.*;
public class Insert_element_array 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr=new int[N];
        int[] copy=new int[N+1];
        for(int ind=0;ind<N;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        int position=sc.nextInt();
        int element=sc.nextInt();
        for(int ind=0;ind<position;ind++)
        {
            copy[ind]=arr[ind];
        }
        copy[position]=element;
        for(int ind=position+1;ind<N+1;ind++)
        {
            copy[ind]=arr[ind-1];
        }
        for(int ind=0;ind<N;ind++)
        {
            System.out.print(arr[ind]+" ");
        }
        System.out.println();
        for(int ind=0;ind<=N;ind++)
        {
            System.out.print(copy[ind]+" ");
        } 
    }
}
*/
import java.util.*;
public class Insert_element_array 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        /*
        char ch=sc.next().charAt(0);
        float F=sc.nextFloat();
        double D=sc.nextDouble();
        System.out.printf("%.2f",F);
        System.out.println();
        System.out.printf( "The output is %.2f only",D);
        System.out.println();
        System.out.print(ch);
        */

        /* 
        int N=sc.nextInt();
        int[] arr1=new int[N];
        int[] arr2=new int[N];
        int sum=0;
        for (int ind = 0 ; ind < N ; ind++)
        {
            arr1[ind]=sc.nextInt();
            arr2[ind]=sc.nextInt();
            sum=sum+(arr1[ind]*arr2[ind]);
        }
        double avg=(double)sum/N;
        System.out.printf("%.2f",avg);
        */

        int N=sc.nextInt();
        int[] arr=new int[N];
        for(int ind=0;ind<N;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        int position=sc.nextInt();
        for(int ind=position;ind<N-1;ind++)
        { 
            arr[ind]=arr[ind+1];
        }
        N--;
        for(int ind=0;ind<N;ind++)
        {
            System.out.print(arr[ind]+" ");
        }
    }
}       