import java.io.PrintWriter;
public class Jm
{
	public static void main(String[] args)
	{
	try
     {	   
		PrintWriter obj = new PrintWriter("abc.txt");
		obj.println("I am from bolpur");
		obj.close();
	 }
     catch(Exception e)
	 {
        System.out.println("Exception Occured");
	 }		 
	}
}