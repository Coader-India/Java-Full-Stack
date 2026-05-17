import java.util.*;
public class Pv
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println(10/0);
		}
		catch(ArithmeticException e)
	    {
            System.out.println("A no. can't be divided by zero");
		}			
		System.out.println("Hellow");
		finally
		{
			System.out.println("Database Closed");
		}
	}
}