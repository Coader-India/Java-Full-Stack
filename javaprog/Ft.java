import java.util.*;
public class Ft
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
		try
		{
		  finally
		  {
			System.out.println("Server under maintainance");
		  }
	    }
        catch(Exception e)
		{
             System.out.println("Error 404");
		}			
	}
}