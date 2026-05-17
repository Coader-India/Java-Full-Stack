import java.util.*;
class Eo1
{
	private int a,b,c;
	public void add(int x,int y)
	{
		a = x;
		b = y;
		c = x+y;
		
		System.out.println("The addition of "+a+" and "+b+" is "+c);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two integer's:");
		
		int i = sc.nextInt();
		int j = sc.nextInt();
		
		Eo1 obj = new Eo1();
		obj.add(i,j);
	}
}