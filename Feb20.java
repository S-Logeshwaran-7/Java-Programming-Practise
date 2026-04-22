//----------------------
// import java.util.*;
// public class Feb20 
//     {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int size=sc.nextInt();
//         int[] arr=new int[size];
//         for(int ind=0;ind<size;ind++)
//         {
//             arr[ind]=sc.nextInt();
//         }
//         sc.close();
//         Arrays.sort(arr);
//         System.out.println((size%2==0)?arr[(size/2)-1]:arr[size/2]);
//     }    
// }

//--------------------------LeetCode:3151  >if arr[i] & arr[i+1] is both odd or even --. not else Special array-------------------
// import java.util.*;
// public class Feb20 
//     {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int size=sc.nextInt();
//         int[] arr=new int[size];
//         for(int ind=0;ind<size;ind++)
//         {
//             arr[ind]=sc.nextInt();
//         }
//         sc.close();
//         boolean flag=true;
//         for(int ind=0;ind<size-1;ind++)
//         {
//             if((arr[ind]%2==0 && arr[ind+1]%2==0) || (arr[ind]%2!=0 && arr[ind+1]%2!=0))
//             {
//                 flag=false;
//                 break;
//             }
//         }
//         System.out.println((flag)?"Special Array":"Not");
//     }    
// }

// ------------inverse ind and value------------------
// import java.util.*;
// public class Feb20 
//     {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int size=sc.nextInt();
//         int[] arr=new int[size];
//         for(int ind=0;ind<size;ind++)
//         {
//             arr[ind]=sc.nextInt();
//         }
//         sc.close();
//         int[] arr2=new int[size];
//         for(int i=0;i<size;i++)
//         {
//             arr2[arr[i]]=i;
//         }
//         for(int i=0;i<size;i++)
//         {
//             System.out.print(arr2[i]+" ");
//         }
//     }    
// }

// import java.util.*;
// public class Feb20 
//     {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int size=sc.nextInt();
//         int[] arr=new int[size];
//         for(int ind=0;ind<size;ind++)
//         {
//             arr[ind]=sc.nextInt();
//         }
//         sc.close();
//         boolean flag=false;
//         for(int ind=size-1;ind>=0;ind--)
//         {
//             if(arr[ind]<9)
//             {
//                 flag=true;
//                 arr[ind]++;
//                 break;
//             }
//             arr[ind]=0;
//         }
//         if(flag)
//         {
//             for(int i=0;i<size;i++)
//             {
//                 System.out.print(arr[i]+" ");
//             }
//         }
//         else
//         {
//             size++;
//             int[] arr2=new int[size];
//             arr2[0]=1;
//             for(int i=0;i<size;i++)
//             {
//                 System.out.print(arr2[i]+" ");
//             }
//         }    
//     }    
// }

import java.util.*;
public class Feb20 
    {
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int ind=0;ind<size;ind++)
        {
            arr[ind]=sc.nextInt();
        }
        sc.close();
        boolean flag=false;
        for(int ind=size-1;ind>=0;ind--)
        {
            if(arr[ind]<9)
            {
                flag=true;
                arr[ind]++;
                break;
            }
            arr[ind]=0;
        }
        if(flag)
        {
            for(int i=0;i<size;i++)
            {
                System.out.print(arr[i]+" ");
            }
        }
        else
        {
            size++;
            int[] arr2=new int[size];
            arr2[0]=1;
            for(int i=0;i<size;i++)
            {
                System.out.print(arr2[i]+" ");
            }
        }    
    }    
}