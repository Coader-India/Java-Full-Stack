import java.util.*;
public class RTR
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
		    System.out.println(e.getMessage());
		}
	}
}