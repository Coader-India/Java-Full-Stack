class Stacktrace1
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
		System.out.println(10/0);
        fun3();
	}
	public static void fun3()
	{
		System.out.println("Hi");
	}
}