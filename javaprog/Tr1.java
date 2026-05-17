import java.io.PrintWriter;
public class Tr1
{
	public static void main(String[] args)
	{
		try
		{
		  PrintWriter obj = new PrintWriter("Bolpur.txt");
		  obj.println("I am from Bolpur");
		  obj.close();
		}
         catch(Exception e)
		 {
            System.out.println("Solved");
		 }	 
	}
}