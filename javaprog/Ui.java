import java.io.PrintWriter;
public class Ui
{
	public static void main(String[] args)
	{
	try
     {	   
		System.out.println("Hi");
		System.out.println(10/0);
		System.out.println("Hellow");
	 }
     catch(ArithmeticException e)
	 {
        System.out.println("A no. can't be divided by zero");
	 }		 
	}
}