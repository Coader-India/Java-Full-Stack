import java.util.*;
public class Wrong
{
	private int a,b,c;
	public void add(int x,int y)
	{
		a=x;
		b=y;
		c=x+y;
		
		System.out.println("The addition of "+a+" and "+b+" is "+c);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number's");
		
		int i=sc.nextInt();
		int j=sc.nextInt();
		
		Wrong obj=new Wrong();
		obj.add(i,j);
	}
}