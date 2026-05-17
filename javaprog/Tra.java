public class Tra
{
	public static void main(String[] args)
	{
		fun1();
	}
	public static void fun1()
	{
		fun2();
	}
	public static void fun2()
	{
		fun3();
	}
	public static void fun3()
	{
		int x = 20/0;
	}
}