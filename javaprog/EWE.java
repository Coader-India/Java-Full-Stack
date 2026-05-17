import java.util.*;
public class EWE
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
		catch(Exception e)
		{
		    System.out.println("ERROR 404");
		}
	}
}