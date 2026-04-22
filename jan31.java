/*
-------------Case Conversion--------------
  String str=sc.nextLine();
        String str2=str.toLowerCase();
        String[] arr=str2.split(" ");
        for(String word : arr)
        {
            if(word.charAt(0)>='A' && word.charAt(0)<='Z')
            {
                System.out.print(word+" ");
            }
            else
            {
                char[] ch=word.toCharArray();
                for(int i=0;i<ch.length;i++)
                {
                    if(ch[0]>='a' && ch[0]<='z')
                    {
                        ch[0]-=32;
                    }
                    System.out.print(ch[i]);
                }
                System.out.print(" "); 
            }
        }
            ---------------------Bit wise operations - Left shift , Rightshift ---------------
                    Scanner sc=new Scanner(System.in);
        int n=60;
        int x=5;
        int ans=n>>x;
        System.out.println(ans);
        int i=2;
        int quo;
        int rem;
        String Str="";
         while(ans!=0)
         {
            quo=ans/i;
            rem=ans%i;
            ans=quo;
            //Str+=rem;
            Str=rem+Str;
         }
        //  StringBuilder sb=new StringBuilder(Str);
        //  System.out.println(sb.reverse());
        System.out.println(Str);
        ------------------
 */
// import java.util.*;
// public class jan31 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n1=sc.nextInt();
//         int n2=sc.nextInt();
//         //Swapping two numbers
//         // n2=n1^n2;
//         // n1=n1^n2;
//         // n2=n1^n2;
//         System.out.printf("n1 = "+n1+"\nn2 = "+n2);
//     }
// }
import java.util.*;
public class jan31 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        sc.close();
        int a=26;
        int b=37;
        a=a^b;
        b=a^b;
        a=a<<2;
        b=b>>3;
        System.out.println(a+" "+b);
        System.out.println(a&a);
        System.out.println(a|b);
    }
}