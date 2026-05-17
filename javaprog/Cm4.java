import java.util.*;
class P1
{
  int a,b;	
  public void input()
  {	  
	a = 20;
	b = 70;
  }	
}
class C1 extends P1
{
	public void add()
	{
		System.out.println("Sum = "+(a+b));
	}
}
class C2 extends P1
{
	public void multi()
	{
		System.out.println("Multiplication = "+(a*b));
	}
}
public class Cm4
{
	public static void main(String[] args)
	{
	 C1 obj1 = new C1();
	 obj1.input();
	 obj1.add();
	 
	 C2 obj2 = new C2();
	 obj2.input();
	 obj2.multi();
	}
}