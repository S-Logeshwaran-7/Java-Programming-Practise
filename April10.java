import java.util.*;
class April10
{
	public static void main(String[] args) 
	{
	    List<Integer> li=new ArrayList<>();
	    li.add(6);
	    li.add(5);
	    li.add(4);
	    li.add(1);
	    li.add(2);
	    li.add(3);
	    System.out.println(li);
	    //Collections.rotate(li,2);
	    Collections.sort(li);
	    System.out.print(li);
		
	}	   
}
