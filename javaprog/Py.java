import java.util.*;
public class Py
{
	public static void main(String [] args)
	{
		try
		{
		  System.out.println("Hi");
		  System.out.println(10/0);
		  System.out.println("Hello");
		}
		catch(Exception e)
		{
			System.out.println("No can't be divided");
		}
		catch(Exception e)
		{
		    System.out.println("Alas!! You are dividing a  number by zero.A no. can't be divided by zero.");	
		}
	}
}