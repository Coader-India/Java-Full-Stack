import java.util.*;
public class Sty
{
	public static void main(String[] args)
	{
		Sty obj=new Sty();
		obj.fun1();
	}
	public void fun1()
	{
		fun2();
	}
	public void fun2()
	{
		fun3();
	}
	public void fun3()
	{
		fun4();
	}
	public void fun4()
	{	
        fun5();		
	}
	public void fun5()
	{
		System.out.println(10/0);
	}
}