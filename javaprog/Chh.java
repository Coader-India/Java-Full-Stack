import java.io.*;
class Chh
{
	public static void main(String[] args)
	{
		try
		{
		PrintWriter obj=new PrintWriter("kkr.txt");
		obj.println("I love India");
		obj.close();
		}
		catch(Exception e)
		{
		   System.out.println("File not found in the directory");	
		}
	}
}