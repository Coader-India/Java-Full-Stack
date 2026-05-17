import java.util.*;
public class ERT
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello");
			System.out.println(10/0);
			System.out.println("Hii");
		}
		System.out.println("HIIII");
		finally
		{
			System.out.println("Database Close");
		}
	}
}