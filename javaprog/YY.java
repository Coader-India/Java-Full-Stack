import java.util.*;
class I1
{
	int x,y;
	public void input()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Two integer's:");
		
		x = sc.nextInt();
		y = sc.nextInt();
	}
}
class H1 extends I1
{
	public void add()
	{
	   System.out.println("The addition of "+x+" and "+y+" is "+(x+y));
	}
}
class H2 extends I1
{
	public void sub()
	{
	   System.out.println("The substraction of "+x+" and "+y+" is "+(x-y));
	}
}
public class YY
{
	public static void main(String[] args)
	{
		H1 ob1 = new H1();
		ob1.input();
		ob1.add();
		
		H2 ob2 = new H2();
		ob2.input();
		ob2.sub();
	}
}