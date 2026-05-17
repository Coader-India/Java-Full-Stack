import java.util.*;
class I1
{
	public void add()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number's");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("The addition of "+a+" and "+b+" is "+(a+b));
	}
}
public class TT extends I1
{
	public static void main(String[] args)
	{
		TT obj=new TT();
		obj.add();
	}
}