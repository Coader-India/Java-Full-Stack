class A
{
	public void p1()
	{
		System.out.println("Gold");
	}
	public void m1()
	{
		System.out.println("Good Morning");
	}
}
class B extends A
{
	public void m1()
	{
		System.out.println("Good Afternoon");
	}
}
public class Overiding
{
	public static void main(String[] args)
	{
		A obj1 = new A();
		obj1.m1();
		
		B obj2 = new B();
		obj2.m1();
		
		A obj3 = new B();
		obj3.m1();
		obj3.p1();
	}
}