public class twopinter {
    public static void main(String[] args) {
        //int[] arr={0,0,0,0,0,0,0,0,9}; 
         int[] arr={0,9,2,0,1,0,4,0,3}; 
        //int[] arr={1,0,2,0,0,0,0,0,0,1}; 
        int z=0;
        int nz=0;
        while( nz<arr.length)
        {
            if(arr[nz]!=0)
            {
                int temp=arr[z];
                arr[z]=arr[nz];
                arr[nz]=temp;
                z++;
                nz++;
            }
            else
            {
                nz++;
            }
        }
        for(int k=0;k<arr.length;k++)
        {
            System.out.print(arr[k]+" ");
        }
    }
    
}
