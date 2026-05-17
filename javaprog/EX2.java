import java.io.PrintWriter;
import java.io.FileNotFoundException;
public class EX2
{
	public static void main(String[] args)
	{
		try{
	   PrintWriter obj = new PrintWriter("india.txt");
       obj.println("I love my country");
       obj.close();
		}
catch(FileNotFoundException e)
{
  System.out.println("Solved");
}	
	}
}