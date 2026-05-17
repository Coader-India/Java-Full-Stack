class Trycatch
{
	public static void main(String[]args)
	{
	System.out.println("Hello");
	try
	{
	System.out.println(10/0);
	}
	catch(ArithmeticException e)
	{
		System.out.println("A number can't be devide by zero");
	}
	System.out.println("Hi");
	}
}