import java.util.Scanner;
public class digitseparation
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int pv=1;
        int sum=0;
        while(num/pv!=0)
        {
            int dig=num/pv%10;
            pv=pv*10;                      //Harshad Number
            sum=sum+dig;
        }
        System.out.printf((sum==0)?"Harshad":"Not");
    }    
}