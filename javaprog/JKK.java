import java.io.PrintWriter;
public class JKK
{
	public static void main(String[] args)
	{
	try
	{
		PrintWriter obj = new PrintWriter("Exc.txt");
		obj.println("Hello Guys");
		obj.close();
		}
		catch(Exception e)
		{
		   System.out.println("Solved");
		}
	}
}