 //Getting input as a String 
        // String ss=new String("Class room");
        // ss=sc.next();
 //System.out.println(str.substring(8,12));----To Print a Sub-string
 // if(ch[i]=='a')----To Print 'a' in a String     or     if(i%2==0)
//  if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u') ----vowels count----------yl
//  {
//      count++;
//  }     
//----or-----
   // char[] ch=str.toCharArray();
    // int count=0;
    // for(int i=0;i<ch.length;i++)
    // {
    //     if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u') 
    //     {
    //         count++;
    //     }    
    // }
//-------Deleting vowels in a String
// for(int i=0;i<str.length();i++)
//         {
//             if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u')
//             {
//                 continue;
//             }
//             System.out.print(str.charAt(i));
//         }    
import java.util.*;
public class Strings 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        char[] ch=str.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u')
            {
                for(int j=ch.length-1;j>=0;j--)
                {
                    if(ch[j]=='a'||ch[j]=='e'||ch[j]=='i'||ch[j]=='o'||ch[j]=='u')
                    {
                        char temp=ch[i];
                        ch[i]=ch[j];
                        ch[j]=temp;
                    }
                }
            }
            System.out.print(ch[i]);
        }    
        sc.close();
    }
} 