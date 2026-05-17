import java.util.*;
public class Cm6
{
	public static void main(String[] args)
	{
		Cm6 obj = new Cm6();
		obj.fun1();
	}
	public void fun1()
	{
	   System.out.println("India");
       fun2();	   
	}
	public void fun2()
	{
		System.out.println("West Bengal");
		fun3();
	}
	public void fun3()
	{
	    System.out.println("Birbhum");
        fun4();		
	}
	public void fun4()
	{
		System.out.println("Bolpur");
		System.out.println(10/0);
	}
}