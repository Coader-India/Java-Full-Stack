import java.util.*;
public class Hj
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println(10/0);
		}
		System.out.println("Hello");
		catch(ArithmeticException e)
		{
			System.out.println("A no. can't be divided by zero");
		}
	}
}