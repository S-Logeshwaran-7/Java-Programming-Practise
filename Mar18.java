import java.util.*;
public class Mar18 
{
    static void swap(char[] arr,int i,int fi)
    {
        char temp=arr[i];
        arr[i]=arr[fi];
        arr[fi]=temp;
    }
    public static void permute(char[] arr,int fi)
    {

    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        //int n=sc.nextInt();
        String s=sc.next();
        sc.close();
/*
        //Reduced Subtracted Form
        String s="";
        int res=0;
        while(n>99)
        {
            s=Integer.toString(n);
            for(int i=0;i<s.length()-1;i++)  
            {
                res=res*10+Math.abs((int)(s.charAt(i))-(int)(s.charAt(i+1)));
            }
            n=res;
            res=0;
        }    
        System.out.println(n);
        //Reduced Subtracted Form
        int res=0;
        int pv=1;
        while(n>99)
        {
            res=0;
            pv=1;
            while(n>9)
            {
                int dig1=n%10;
                int dig2=(n/10)%10;
                int diff=Math.abs(dig1-dig2);
                res=res+(pv*diff);
                pv*=10;
                n/=10;
            }
            n=res;
        }
        System.out.println(res);
*/
        
        // Print all the permutations of a String
        permute(s.toCharArray(),0);
    }
}