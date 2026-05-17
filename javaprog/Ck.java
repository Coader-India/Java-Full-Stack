import java.io.PrintWriter;
public class Ck
{
	public static void main(String[] args)
	{
		PrintWriter obj = new PrintWriter("Bolpur.txt");
		obj.println("I am from Bolpur");
		obj.close();
	}
}