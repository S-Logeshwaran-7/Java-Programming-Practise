// import java.util.*;
// public class feb18 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         // given a number and r rotate a given number
//         int Num=sc.nextInt(); // 12345
//         int rot=sc.nextInt();
//         sc.close();
//         // count of a number
//         int count=0;
//         int pv = 1;
//         int copy = Num;
//         while(Num!=0)
//         {
//             Num=Num/10;
//             count++;
//             pv *= 10;
//         } 
//         Num = copy;
//         pv = pv / 10;
//         rot = rot % count ; // --> 108 % 5 --> 3
//         if(rot < 0)
//         {
//             rot = rot + count ;
//         }
//         for(int i=1;i<=rot;i++)
//         {
//             int rem = Num % 10;
//             int quo = Num / 10;
//             Num = rem * pv + quo;
//             System.out.println(Num);
//         }
//     }
// }

// import java.util.*;
// public class feb18 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         // given a number and r rotate a given number
//         int Num=sc.nextInt(); // 12345
//         int rot=sc.nextInt();
//         sc.close();
//         // count of a number
//         int count=0;
//         int copy = Num;
//         while(Num!=0)
//         {
//             Num=Num/10;
//             count++;
//         } 
//         Num = copy;
//         rot = rot % count;
//         if(rot < 0)
//         {
//             rot = rot + count;
//         }
//         int pv1=(int)Math.pow(10,rot);
//         int First_Half = Num%pv1;
//         int Second_Half = Num/pv1;
//         int pv2= (int)Math.pow(10,count - rot);
//         Num = First_Half*pv2+Second_Half;
//         System.out.println(Num);
//     }
// }

// import java.util.*;
// public class feb18 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         // find the frequency of each digits
//         long num=sc.nextLong();
//         sc.close();
//         for(int i=0;i<=9;i++)
//         {
//             int freq=0;
//             long copy = num;
//             while(num!=0)
//             {
//                 int rem = (int)(num%10);
//                 if(rem == i)
//                 {
//                     freq++;
//                 }
//                 num = num/10;
//             }
//             num=copy;
//             System.out.println(i +" --> "+ freq);
//         }
//     }
// }

// import java.util.*;
// public class feb18 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         // Airplane --> Premium seat or Standard Seat
//         int num=sc.nextInt();
//         sc.close();
//         int pos=0;
//         int oc=0;
//         int ec=0;
//         while(num!=0)
//         {
//             int dig=num%10;
//             pos++;
//             if(pos%2==0)
//             {
//                 ec+=dig;
//             }
//             else
//             {
//                 oc+=dig;
//             }
//             num/=10;
//         }
//         System.out.print((ec>oc)?"Premium Seat":"Standard Seat");
//     }
// }

import java.util.*;
public class feb18 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        // Airplane --> Premium seat or Standard Seat
        int num=sc.nextInt();
        sc.close();
        int pos=0;
        int temp=0;
        while(num!=0)
        {
            int dig=num%10;
            num/=10;
            temp=dig;
            if(dig==temp)
            {
               
            }
        }
        System.out.print((ec>oc)?"Premium Seat":"Standard Seat");
    }
}
