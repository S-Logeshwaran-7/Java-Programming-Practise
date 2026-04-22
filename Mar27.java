import java.util.*;
public class Mar27 
{
    public static void buddyStrings(String s, String goal) 
    {
        if(s.length()!=goal.length())
        {
            //return false;
        }
        int i =0;
        char temp1=0;
        char temp2=0;
        boolean isFull=false;
        while(i<s.length())
        {
            if(s.charAt(i)==goal.charAt(i))
            {
                i++;
            }
            else
            {
                if(s.charAt(i)!=goal.charAt(i) && !isFull)
                {
                    temp1=s.charAt(i);
                    s.replace(s.charAt(i),'0');
                    isFull=true;
                    i++;
                }
                if(s.charAt(i)!=goal.charAt(i) && isFull)
                {
                    temp2=s.charAt(i);
                    
                    i++;
                }
            }
        }
        System.out.println(temp1);
        System.out.println(temp2);
        System.out.println(s.replace(temp1,temp2));
        System.out.println(s.replace(temp2,temp1));
        if(s.equals(goal))
        {
            //return  true;
        }
        else
        {
            //return false; 
        }
    }
    public static void main(String[] args) 
    {
        String s="abcd";
        String goal="acbd";
        buddyStrings(s,goal);
    }
}