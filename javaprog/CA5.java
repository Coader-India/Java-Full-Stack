import java.util.*;
class Parent
{
	int num;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an integer to check:");
		
		num=sc.nextInt();
	}
}
class Child1 extends Parent
{
	int rev,rel=0,cpy;
	public void loop()
	{
		cpy = num;
		while(cpy!=0)
		{
		   rev=cpy%10;
		   rel=rel*10+rev;
		   cpy=cpy/10;
		}
	}
}
public class CA5 extends Child1
{
	public void check()
	{
		if(rel == num)
		{
			System.out.println(num+" is a palindrom number");
		}
		else
		{
			System.out.println(num+" is 'NOT' a palindrom number");
		}
	}
	public static void main(String[] args)
	{
		CA5 obj = new CA5();
		obj.accept();
		obj.loop();
		obj.check();
	}
}