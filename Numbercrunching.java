public class Numbercrunching 
{
    public static void main(String[] args) 
    {
        int N=123345;
        int pv=1;
        int[] arr=new int[10];
        while(N/pv!=0)
        {
            int dig=N/pv%10;
            pv=pv*10;
            if(arr[dig]==0)
                arr[dig]=1;
            else 
                arr[dig]=arr[dig]+1;
        }
        for (int ind=0;ind<10;ind++)
        {
            if(arr[ind]==0 && arr[ind]==1)
            {
                System.out.print("Unique Digit");
            }    
            else
            {
                System.out.print("Not Unique Digit");5
            }    
        }
        
    }    
}
