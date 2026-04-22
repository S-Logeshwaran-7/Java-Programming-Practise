// import java.util.*;
// public class Feb8 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int Num=sc.nextInt();
//         print_recursion(Num);
//         sc.close();                                       
//     }
//     public static void print_recursion(int Num)
//     {

//         if(Num==1)
//         {
//             System.out.println(Num);
//         }
//         else
//         {
//             print_recursion(Num-1);
//             System.out.println(Num);
//         }    
//     }
// }

// import java.util.*;
// public class Feb8 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int Num=sc.nextInt();
//         int sum=SumOfN(Num);
//         System.out.println(sum);
//         sc.close();                                       
//     }
//     public static int SumOfN(int Num)
//     {
//         if(Num==1)
//         {
//             return 1;
//         }
//         return Num+SumOfN(Num-1);
//     }
// }

import java.util.*;
public class Feb8 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int Num=sc.nextInt();
        int sum=SumOfN(Num);
        System.out.println(sum);
        sc.close();                                       
    }
    public static int SumOfN(int Num)
    {
        if(Num==1)
        {
            return 1;
        }
        return Num+SumOfN(Num-1);
    }
}