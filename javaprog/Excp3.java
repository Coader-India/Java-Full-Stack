public class Excp3
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("St1");
			System.out.println(99/0);
			System.out.println("St2");
		}
		catch(ArithmeticException e)
		{
			System.out.println("St3");
		}
	}
}