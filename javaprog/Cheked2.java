import java.io.*;
class Cheked2
{
public static void main(String[] args)
{
	try
	{
	PrintWriter pw=new PrintWriter("abc.txt");
	pw.println("Hellow");
	}
	catch(FileNotFoundException e)
	{
		System.out.println("Their is no file named as 'abc.txt'");
	}
}
}