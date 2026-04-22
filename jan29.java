/* 
import java.util.*;
public class jan29 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        String str =sc.nextLine();
        char[] ch=str.toCharArray();
        //CASE CONVERSION
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>='a' && ch[i]<='z') 
            {
                //ch[i]-=32;//LOWER TO UPPER
                //ch[i]=(char)('A'-'a'+ch[i]);//LOWER TO UPPER
                System.out.print(ch[i]);
            }
            else if(ch[i]>='A' && ch[i]<='Z') 
            {
                //ch[i]+=32;//UPPER TO LOWER
                //ch[i]=(char)(ch[i]-'A'+'a');//UPPER TO LOWER
                System.out.print(ch[i]);
            }
            else
            {
                System.out.print(ch[i]);
            }
        }
    } 
}
*/    
import java.util.*;
public class jan29 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        sc.close();
        int i=2;
        int q=0;
        int r=0; 
        String str="";
        while(n!=0)
        {
            r=n%i;
            q=n/i;
            n=q;
            str+=r;
        }   
        StringBuffer sb=new StringBuffer(str); 
        System.out.print(sb.reverse()+" ");
    } 
}
