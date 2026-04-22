import java.util.*;
public class Mar25 
{
    public static void main(String[] args) 
    {
        //Scanner sc=new Scanner(System.in);
        //sc.close();
        int[] arr1={-2,0,3,-5,2,-1};
        int[] arr2=new int[6];
        int l=2,r=4;
        for(int i=0;i<6;i++)
        {
            if(i==0)
            {
                arr2[i]=arr1[i];
            }
            else
            {
                arr2[i]=arr2[i-1]+arr1[i];
            }
            System.out.println(arr2[i]);
        }
        if(l==0)
        {
            System.out.println(arr2[r]);
        }
        else
        {
            System.out.println(arr2[r]-arr2[l-1]);
        }
    }    
}

