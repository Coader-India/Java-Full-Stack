import java.util.*;
public class Final
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println(10/0);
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