import java.util.*;
public class St2
{
	public static void main(String [] args)
	{
		try
		{
		  System.out.println("Statement 1");
		  System.out.println(10/0);
		  System.out.println("Statement 3");
		}
		catch(ArithmeticException e)
		{
		    System.out.println("Statement 4");	
		}
		System.out.println("Statement 5");	
	}
}