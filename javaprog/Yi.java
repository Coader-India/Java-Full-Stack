import java.io.PrintWriter;
public class Yi
{
	public static void main(String[] args)
	{
	try
     {	   
		System.out.println("Statement 1");
		System.out.println(10/0);
		System.out.println("Statement 3");
	 }
     catch(ArithmeticException e)
	 {
        System.out.println(e.getMessage());
	 }	 
	}
}