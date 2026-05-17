import java.util.*;
class Parent
{
	int a,b;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two integer's:");
		a=sc.nextInt();
		b=sc.nextInt();
	}
}
class Child1 extends Parent
{
   public void add()
   {
      System.out.println("The Addition of "+a+" and "+b+" is "+(a+b));
   }	   
}
class Child2 extends Parent
{
	public void sub()
	{
		System.out.println("The substraction of "+a+" and "+b+" is "+(a-b));
	}
}
public class CA4
{
   public static void main(String[] args)
   {
       Child1 ob1 = new Child1();
	   ob1.accept();
	   ob1.add();
	   
	   Child2 ob2 = new Child2();
	   ob2.accept();
	   ob2.sub();
   }	   
}