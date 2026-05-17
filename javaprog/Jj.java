import java.util.*;
public class Jj
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hi");
			System.out.println(10/0);
			System.out.println("Hello");
		}
		catch(NullPointerException e)
		{
			System.out.println("A no. can't be divided by zero");
		}
		finally
		{
		   System.out.println("Database Closed");
		}
	}
}