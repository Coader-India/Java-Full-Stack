import java.util.*;
public class St3
{
	public static void main(String [] args)
	{
		try
		{
		  System.out.println("Statement 1");
		  System.out.println(10/0);
		  System.out.println("Statement 3");
		}
		catch(NullPointerException e)
		{
		    System.out.println("Statement 4");	
		}
		System.out.println("Statement 5");	
	}
}