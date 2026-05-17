import java.util.*;
public class Trace
{
	public static void main(String[] args)
	{
		fun1();
		System.out.println("India");
	}
	public static void fun1()
	{
		fun2();
		System.out.println("West Bengal");
	}
	public static void fun2()
	{
		fun3();
		System.out.println("Birbhum");
	}
	public static void fun3()
	{
		fun4();
		System.out.println("Bolpur");
	}
	public static void fun4()
	{
		try
		{
		  System.out.println(10/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("A no. can not be divided by zero");
		}
		System.out.println("Makarampur");
	}
}