public class Excp
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("St1");
			int x=100/0;
			System.out.println("St2");
		}
		catch(ArithmeticException e)
		{
			System.out.println("St3");
		}
	}
}