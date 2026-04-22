public class Mar4 
{
    public static void main(String[] args) 
    {
        int[] arr={4,2,0,3,2,5};
        //  Doubt--> Leetcode : 42
        int i=0;
        int j=0;
        int lb=0;
        int rb=0;
        int wl=0;
        int tw=0;
        int res=0;
        for(i=1;i<=arr.length-2;i++)
        {
            lb=arr[i];
            for(j=0;j<=i-1;j++)
            {
                if(arr[i]>lb)
                {
                    lb=arr[j];
                }
            }
            rb=arr[i];
            for(j=i+1;j<=arr.length-1;j++)
            {
                if(arr[j]>rb)
                {
                    rb=arr[j];
                }
            }
            wl=Math.min(lb,rb);
            tw=wl-arr[i];
            res+=tw;
        }    
        System.out.println(res);
    }    
}
