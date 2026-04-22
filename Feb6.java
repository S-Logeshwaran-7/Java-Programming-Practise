// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
// --------------------MY LoGIC---------------
//         String str=Integer.toBinaryString(N);
//         System.out.println(str);   
//         int count=0;
//         for(int i=0;i<str.length();i++)
//         {
//             if(str.charAt(i)=='1')
//             {
//                 count++;
//             }
//         }     
//         System.out.println(count);
//         sc.close();
//     }
// }

// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
//         int count=0;
//         while(N!=0)
//         {
//             if((N&1)==1)
//             {
//                 count++;
//             }
//             N=N>>1;
//         }
//         System.out.println("Zero counts in Bits : "+(32-count));
//         System.out.println("Ones count in Bits : "+count);
//         sc.close();
//     }
// }

// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         //on a Bit at Kth Position if it is off.If already on leave it
//         int N=sc.nextInt();
//         int K=sc.nextInt();
//         int pos=1<<(K-1);
//         N=N|pos;
//         System.out.println(N);
//         sc.close();
//     }
// }

// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
//         int K=sc.nextInt();
//         //Check whether a Bit is ON or OFF
//         int pos=1<<(K-1);
//         if((N&pos)!=0)
//         {
//             System.out.println("Bit is ON");
//         }
//         else
//         {
//             System.out.println("Bit is OFF");
//         }
//         sc.close();
//     }
// }

// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
//         int K=sc.nextInt();
//         int pos=1<<(K-1);
//         //If a Bit is On , then OFF it ----- else leave it
//         int off_bit=N&pos;
//         int res=off_bit^N;
//         System.out.println(res);
//         sc.close();
//     }
// }

// import java.util.*;
// public class Feb6 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         //A Number is considered as sparse if it does not have a consecutive 1
//         //     1100 ---- Not Sparse
//         //     10101 --- Sparse
//         int N=sc.nextInt();
//         int res=N>>1;
//         System.out.print(((res&N)==0)?"Sparse":"Not Sparse");
//         sc.close();
//     }
// }

import java.util.*;
public class Feb6 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        //nth Multiple of 7
        //  ip :  4   7  10
        //  op : 28  49  70
        int N=sc.nextInt();
        System.out.println(7<<N-1);
        sc.close();
    }
}