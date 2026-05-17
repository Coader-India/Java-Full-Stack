import java.util.*;
public class PQI
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello");
			System.out.println(10/0);
			System.out.println("Hii");
		}
		catch(Exception e)
		{
		    System.out.println("ERROR 404");
		}
		catch(ArithmeticException e)
		{
			System.out.println("$$");
		}
	}
}