import java.util.*;
public class Array_Basics 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        /*
        ---------------------------------Delete An Element in an Array----------------------------------
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int ind=0;ind<n;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        int pos=sc.nextInt();
        int[] newArr=new int[n-1];
        for(int ind=0;ind<pos;ind++)
        {
            newArr[ind]=arr[ind];
        }
        for(int ind=pos;ind<n-1;ind++)
        {
            newArr[ind]=arr[ind+1];
        }
        for(int ind=0;ind<n-1;ind++)
        {
            System.out.print(newArr[ind]+" ");
        }
        */
        /* 
        ---------------------------------Insert An Element in an Array------------------------------------
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int ind=0;ind<n;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        int pos=sc.nextInt();
        int ele=sc.nextInt();
        int[] newArr=new int[n+1];
        for(int ind=0;ind<pos;ind++)
        {
            newArr[ind]=arr[ind];
        }
        newArr[pos]=ele;
        for(int ind=pos+1;ind<n+1;ind++)
        {
            newArr[ind]=arr[ind-1];
        }
        for(int ind=0;ind<n+1;ind++)
        {
            System.out.print(newArr[ind]+" ");
        }
        */    
        /*
        -------------------------------------------Repeating elements in an Array--------------------------------------------------------- 
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int ind=0;ind<n;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        int count=0;
        for(int ind=0;ind<n;ind++)
        {
            for(int j=ind+1;j<n;j++)
            {
                if(arr[ind]==arr[j])
                {
                    System.out.print(arr[ind]+" ");
                    count++;
                    break;
                }
            }
        }
        if(count==0)
        {
            System.out.println("No");
        }
        */
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int ele=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==ele);
            {
                //System.out.println(arr[i]+" ");
                count++;
            }
        }
        System.out.println(ele+" : "+count);
        /* 
        int[] arr={1,2,3,4,5};
        for(int ind=0;ind<arr.length;ind++)
        {
            System.out.print(arr[ind]+" ");
        }
        sc.close();
        */
    }
}