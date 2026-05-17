import java.io.*;
public class Ev2
{
	public static void main(String [] args)
	{
		try
		{
		  PrintWriter obj = new PrintWriter("abc.txt");
		  obj.println("Student Details:");
		  obj.println("Name : Sagnik Dutta");
		  obj.println("Dept.: BCA");
		  obj.println("Year : 1st Year");
		  obj.println("Sec  : A");
		  obj.close();
		}
		catch(Exception e)
		{
		    System.out.println("File not found in the directory");	
		}
	}
}