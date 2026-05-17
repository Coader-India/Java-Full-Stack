import java.util.*;
public class Hi
{
	public static void main(String[] args)
	{
		try
		{
		   System.out.println(10/0);	
		}
		System.out.println("Hi");
		catch(ArithmeticException e)
		{
			System.out.println("A no. can't be divided by zero");
		}
	}
}