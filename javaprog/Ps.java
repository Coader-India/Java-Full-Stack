import java.util.*;
public class Ps
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println(10/0);
		}
		finally
		{
			System.out.println("Database Closed");
		}
	}
}