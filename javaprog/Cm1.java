import java.util.*;
public class Cm1
{
	private int a,b,c;
	public void add(int x , int y)
	{
		a=x;
		b=y;
		c=x+y;
		System.out.println("Sum ="+c);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two integer's:");
		int i=sc.nextInt();
		int j=sc.nextInt();
	    
		Cm1 obj = new Cm1();
		obj.add(i,j);
	}
}