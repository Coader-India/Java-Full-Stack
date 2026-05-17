import java.io.PrintWriter;
public class Cm7
{
	public static void main(String[] args)
	{
		try
		{
	      PrintWriter obj = new PrintWriter("CSK.txt");
	      obj.println("Hard Work is the key of success");
	      obj.close();
		}
		catch(Exception e)
		{
			System.out.println("Ok");
		}
	}
}