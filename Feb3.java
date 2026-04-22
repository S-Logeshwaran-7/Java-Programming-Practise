// import java.util.*;
// public class Feb3 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
//         for(int i=0;i<=N;i++)
//         {
//             int Num=i;
//             if(Num==0)
//             {
//                 System.out.println(Num+" "+0);
//             }
//             else
//             {
//                 int Div=2;
//                 int Quo;
//                 int Rem;
//                 String str="";
//                 while(Num!=0)
//                 {
//                     Quo=Num/Div;
//                     Rem=Num%Div;
//                     Num=Quo;
//                     str=Rem+str;
//                 }
//                 System.out.println(i+" "+str);
//             }    
//         }
//     }
// }

// import java.util.*;
// public class Feb3 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int N=sc.nextInt();
//         for(int i=0;i<=N;i++)
//         {
//             String str=Integer.toBinaryString(i);
//             System.out.println(i+" "+str);
//         }
//     }
// }

import java.util.*;
public class Feb3 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        // int a=0;
        // a=a|1;
        // System.out.println(a);//1    odd-> add+1
        // a=a+1;
        // System.out.println(a);//2    even-> use | bit Manipulation
        // a=a|1;
        // System.out.println(a);//3
        // a=a+1;
        // System.out.println(a);//4
        // a=a|1;
        // System.out.println(a);//5
        // a=a+1;
        // System.out.println(a);//6
        // a=a|1;
        // System.out.println(a);//7
        // a=a+1;
        // System.out.println(a);//8
        int a=0;
        int i=0;
        while(i<8)
        {
            if(i%2==0)
            {
                a=a|1;
                System.out.println(a+" "+Integer.toBinaryString(a));
                i=a;
            }
            else
            {
                a=a+1;
                System.out.println(a+" "+Integer.toBinaryString(a));
                i=a;
            }
        }
    }
}