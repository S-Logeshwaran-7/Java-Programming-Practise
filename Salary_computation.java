import java.util.*;
public class Salary_computation
 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int basic_salary=sc.nextInt();
        double HRA;
        double DA;
        if(basic_salary<15000)
        {
            HRA=0.15*basic_salary;
            DA=0.9*basic_salary;
            double gross_salary=basic_salary+HRA+DA;
            System.out.printf("%.2f",gross_salary);
        }
        else
        {
            HRA=5000;
            DA=0.98*basic_salary;
            double gross_salary=basic_salary+HRA+DA;
            System.out.printf("%.2f",gross_salary);
        }
        sc.close();
    }    
}
