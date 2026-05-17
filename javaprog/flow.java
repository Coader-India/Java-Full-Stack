import java.io.PrintWriter;
public class Flow
{
	public static void main(String[] args)
	{
		try
		{
		System.out.println("Statement 1");
		System.out.println(10/0);
		System.out.println("Statement 3");
		}
		catch(Exception e)
		{
			System.out.println(10/0);
		}
		System.out.println(10/0);
	}
}