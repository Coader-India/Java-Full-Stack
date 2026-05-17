import java.util.Scanner;
class Parent
{
	int num;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check:");
		num=sc.nextInt();
	}
}
class Child1 extends Parent
{
	int cpy,sum=0,dig;
	public void arm()
	{
		cpy=num;
		while(cpy != 0)
		{
			dig=cpy%10;
			sum=sum*10+dig;
			cpy=cpy/10;
		}
		if(num == sum)
		{
			System.out.println(num+" is a Palindrom Number");
		}
		else
		{
			System.out.println(num+" is NOT a Palindrom Number");
		}
	}
}
class Child2 extends Parent
{
  int dig,sum=0,cpy;
  public void palin()
	{
	cpy=num;
	while(cpy != 0)
	{
		dig=cpy%10;
		sum=sum+(dig*dig*dig);
		cpy=cpy/10;
	}
	if(num == sum)
	{
		System.out.println(num+" is an Armstrom NUmber");
	}
	else
	{
		System.out.println(num+" is 'NOT' an Armstrom Number");
	}
  }
}
public class JDD
{
	public static void main(String[] args)
	{
		Child1 ob1 = new Child1();
		ob1.accept();
		ob1.arm();
		
		Child2 ob2 = new Child2();
		ob2.accept();
		ob2.palin();
	}
}