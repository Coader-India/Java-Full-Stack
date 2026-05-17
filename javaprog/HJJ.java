import java.io.PrintWriter;
public class HJJ
{
	public static void main(String[] args)
	{
		PrintWriter obj = new PrintWriter("Exc.txt");
		obj.println("Hello Guys");
		obj.close();
	}
}