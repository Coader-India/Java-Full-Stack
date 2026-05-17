public class Pj
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Good Morning");
			System.out.println(10/0);
			System.out.println("Hello");
		}
		catch(ArithmeticException e)
		{
			System.out.printf("No No");
		}
		catch(ArithmeticException e)
		{
			 System.out.println("Bye Bye");
		}
	}
}