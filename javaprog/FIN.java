import java.util.*;
public class FIN
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello");
			System.out.println(10/0);
			System.out.println("Hii");
		}
		catch(ArithmeticException e)
		{
			System.out.println("$$");
		}
		finally
		{
		  System.out.println("Database Closed");
		}
	}
}