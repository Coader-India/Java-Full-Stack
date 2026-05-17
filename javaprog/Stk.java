public class Stk
{
	public static void main(String[] args)
	{
	   fun1();
       System.out.println("Bolpur");	   
	}
	public static void fun1()
	{
		fun2();
		System.out.println("Birbhum");
	}
	public static void fun2()
	{
		fun3();
		System.out.println("West Bengal");
	}
	public static void fun3()
	{
		int x=10/0;
		System.out.println("India");
	}
}