/*
----------------Factorial using Recursion--------------------
import java.util.*;
   public class Feb13 
   {
      public static int factorial(int N)
      {
         if(N==0 ||  N==1)
         {
            return 1;
         }
         return(N*factorial(N-1));
      }
      public static void main(String[] args) 
      {
         Scanner sc=new Scanner(System.in);
         int N=sc.nextInt();        
         sc.close();
         System.out.println(factorial(N));
      }   
   }
 -------------Product of 2 numbers using Recursion without using * Operator-----------------    
 import java.util.*;
public class Feb13 
{
   public static int Prod(int N1 ,int N2)
   {
      if(N2==0)
      {
         return 0;
      }
      return N1+Prod(N1,N2-1);   
   }
   public static void main(String[] args) 
   {
      Scanner sc=new Scanner(System.in);
      int N1=sc.nextInt();        
      int N2=sc.nextInt();
      sc.close();
      System.out.println(Prod(N1,N2));      
   }   
}
   -----------------Sum of Digits using Recursion---------------- 
import java.util.*;
public class Feb13 
{
   public static int SumofDig(int N)
   {
        if(N==0)                 //if(N<10)
        {
            return 0;            //return N
        }
        return N%10 + SumofDig(N/10);
   }
   public static void main(String[] args) 
   {
      Scanner sc=new Scanner(System.in);
      int N=sc.nextInt();        
      sc.close();
      System.out.println(SumofDig(N));      
   }   
}
   -----------------Reverse a Number using Recursion----------------
   import java.util.*;
public class Feb13 
{
   public static int revNum(int N, int rev)
   {
        if(N==0)
        {
            return rev;
        }
        rev = rev * 10  + N % 10;
        return revNum(N/10,rev);
   }
   public static void main(String[] args) 
   {
      Scanner sc=new Scanner(System.in);
      int N=sc.nextInt();        
      sc.close();
      System.out.println(revNum(N, 0));      
   }   
} 
------------Reverse a String using Recursion-------------
import java.util.*;
public class Feb13 
{
   public static String revString(String str,String rev, int ind)
   {
        if(ind<0)
        {
            return rev;
        }
        rev=rev+str.charAt(ind);
        return revString(str, rev, ind-1);
   }
   public static void main(String[] args) 
   {
      Scanner sc=new Scanner(System.in);
      String str=sc.nextLine();        
      sc.close();
      String rev="";
      System.out.println(revString(str,rev,str.length()-1));      
   }   
}
   -----------------------Use one argument to reverse the String------------------------
 */
import java.util.*;
public class Feb13 
{
   public static String revString(String str,String rev, int ind)
   {
        if(ind<0)
        {
            return rev;
        }
        rev=rev+str.charAt(ind);
        return revString(str, rev, ind-1);
   }
   public static void main(String[] args) 
   {
      Scanner sc=new Scanner(System.in);
      String str=sc.nextLine();        
      sc.close();
      String rev="";
      System.out.println(revString(str,rev,str.length()-1));      
   }   
}