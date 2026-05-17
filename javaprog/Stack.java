class Stack
{
	public static void main(String[]args)
	{
		 fun1();
	}
	public static void fun1()
	{
		fun2();
	    System.out.println("Hi");
	}	
	public static void fun2()
	{
		fun3();
		System.out.println("Hello");
	}
	public static void fun3()
	{
		System.out.println(10/0);
	}
}