public class Msg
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
			System.out.println(e.getMessage());
		}
	}
}