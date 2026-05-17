public class Prio1
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Hello Guys");
			System.out.println(10/0);
			System.out.println("Good Night");
		}
		catch(Exception e)
		{
			System.out.println("NO Entry");
		}
		catch(ArithmeticException e)
		{
			System.out.println("HII");
		}
	}
}