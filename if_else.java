//Arranging the Numbers in an Order using conditional statements
import java.util.*;
public class if_else
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int n3=sc.nextInt();
        int n4=sc.nextInt();
        int Max=Math.max(Math.max(n1,n2),Math.max(n3,n4));
        int Min=Math.min(Math.min(n1,n2),Math.min(n3,n4));
        int Mid1=Math.min(Math.max(n1,n2),Math.max(n3,n4));
        int Mid2=Math.max(Math.min(n1,n2),Math.min(n3,n4));
        if(Mid1>Mid2)
        {
            int Temp=Mid1;
            Mid1=Mid2;
            Mid2=Temp;
        }
        System.out.println(Min+"<"+Mid1+"<"+Mid2+"<"+Max);
        sc.close();
    }
}