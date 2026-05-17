import java.util.*;
public class Do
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
		finally
		{
			System.out.println("Database Closed");
		}
	}
}