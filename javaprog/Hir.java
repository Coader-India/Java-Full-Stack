import java.util.Scanner;
class Parent
{
   String name;
   String sem;
   public void data()
   {
	  System.out.println("-----------");
      System.out.println("Name :"+name);
      System.out.println("Sem  :"+sem);
	 
   }	   
}
class Child1 extends Parent
{
	public Child1()
	{
		name="Sagnik Dutta";
		sem="2st Sem";
	}
}
class Child2 extends Parent
{
	public Child2()
	{
		name="Abhi Sarma";
		sem="2st Sem";
	}
}
public class Hir 
{
	public static void main(String[] args)
	{
		Child1 ob1 = new Child1();
		ob1.data();
		
		Child2 ob2 = new Child2();
		ob2.data();
	}
}