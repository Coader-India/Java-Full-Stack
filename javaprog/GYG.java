import java.util.*;
public class GYG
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
			System.out.println("A no. can not be divided by zero");
		}
	}
}