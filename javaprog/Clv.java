import java.util.*;
public class Clv
{
	int num;
	Clv(int num)
	{
		this.num=num;
	}
	public void check()
	{
		if(num % 2 == 0)
		{
			System.out.println(num+" is an even number");
		}
		else
		{
			System.out.println(num+" is NOT an odd number");
		}
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check:");
		
		int n=sc.nextInt();
		
		Clv obj = new Clv(n);
		obj.check();
	}
}