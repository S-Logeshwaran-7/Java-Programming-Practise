/*
----------------------------------Palindrome-----------------------------------------
Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String res=new String();
        for(int i=str.length()-1;i>=0;i--)
        {
            res=res+str.charAt(i);
        }
        System.out.printf((res.equals(str))?"Palindrome":"Not a Palindrome"); 
---------------------------splitting string based on words--------------------------


*/
import java.util.*;
public class StringPractise 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] sarr=str.split(" ");
        for(String word:sarr)
        {
            
            System.out.print(word+"/");
        }
    }
}