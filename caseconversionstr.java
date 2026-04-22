import java.util.*;
public class caseconversionstr 
{
    public static String Convert(char[] switchcase)
    {
        StringBuffer res=new StringBuffer();
        int size=switchcase.length;
        for(int i=0;i<size;i++)
        {
            if(switchcase[i]>='A' && switchcase[i]<='Z')       //A-65 <-------------> Z-90
            {
                res.append((char)switchcase[i]+32);    
            }
            else if(switchcase[i]>='a' && switchcase[i]<='z')  //a-97 <------------> z-122
            {
                res.append((char)switchcase[i]-32);
            }
            else
            {
                res.append((char)switchcase[i]);
            }
        }
        String str=res.toString();
        return str;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        //Doubt
        char[] switchcase=str.toCharArray();
        Convert(switchcase);
        System.out.print(Convert(switchcase));    
        sc.close();
    }    
}