import java.io.*;;
public class Clock
{
	public static void main(String[] args)
	{
		try
		{
		PrintWriter obj = new PrintWriter("Bengal.txt");
		obj.println("West Bengal");
		obj.close();
		}
		catch(Exception e)
		{
			System.out.println("Printed");
		}
	}
}