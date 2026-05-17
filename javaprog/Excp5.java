public class Excp5
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("St1");
			System.out.println(99/0);
			System.out.println("St2");
		}
		catch(Exception e)
		{
			System.out.println(88/0);
		}
		System.out.println(95/0);
	}
}