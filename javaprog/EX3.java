import java.util.*;
public class EX3
{
	public static void main(String[] args)
	{
		try
		{
		System.out.println("Hello");
		Thread.sleep(1000);
		System.out.println("Guys");
		}
		catch(InterruptedException e)
		{
			System.out.println("Solved");
		}
	}	
}