import java.util.*;
public class Yt
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hi");
			System.out.println(10/0);
			System.out.println("Hello");
		}
		catch(ArithmeticException e)
		{
			System.out.println("A no. can't be divided by zero");
		}
		catch(Exception e)
		{
			System.out.println("A no. can not be divided by zero");
		}
	}
}