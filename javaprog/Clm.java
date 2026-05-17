import java.util.*;
public class Clm
{
	protected int a,b;
	Clm()
	{
		
	}
	public void add(int x,int y)
	{
		a=x;
		b=y;
		System.out.println("The addition of "+a+" and "+b+" is "+(a+b));
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number's");
		int i=sc.nextInt();
		int j=sc.nextInt();
		
		Clm obj = new Clm();
		obj.add(i,j);
	}
}	