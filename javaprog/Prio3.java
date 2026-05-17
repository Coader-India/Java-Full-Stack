public class Prio3
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello Guys");
			System.out.println(10/0);
			System.out.println("Good Night");
		}
		catch(ArithmeticException e)
		{
			System.out.println("NO Entry");
		}
		finally
		{
			System.out.println("Database Closed");
		}
	}
}