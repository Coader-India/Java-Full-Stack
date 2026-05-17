import java.util.*;
public class EX1
{
	public static void main(String[] args)
	{
		System.out.println("World");
		fun1();
	}
	public static void fun1()
	{
		System.out.println("Asia");
        fun2();
	}
	public static void fun2()
	{
		System.out.println("India");
		fun3();
	}
	public static void fun3()
	{
		System.out.println("West Bengal");
		fun4();
	}
	public static void fun4()
	{
		System.out.println("Birbhum");
		fun5();
	}
	public static void fun5()
	{
		System.out.println("Bolpur");
		System.out.println(10/0);
	}
}