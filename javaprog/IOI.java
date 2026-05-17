import java.util.*;
public class IOI
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello");
			System.out.println(10/0);
			System.out.println("Hii");
		}
		catch(NullPointerException e)
		{
			System.out.println("NO EXCEPTION");
		}
	}
}