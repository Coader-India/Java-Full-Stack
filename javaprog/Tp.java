import java.util.*;
public class Tp
{
	private int a,b,c;
	public void add(int x,int y)
	{
		a=x;
		b=y;
		c=x+y;
		System.out.println("The Addition of "+a+" and "+b+" is "+c);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number :\n");
		int i=sc.nextInt();
		int j=sc.nextInt();
		
		Tp obj = new Tp();
		obj.add(i,j);
	}
}