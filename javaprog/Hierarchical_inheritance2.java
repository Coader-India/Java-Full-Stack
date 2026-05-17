import java.util.Scanner;
class Hierarchical_inheritance
{
   public void armstrom(int num)
   {
       int dig,sum=0;
	   int original = num;
	   while(num!=0)
	   {
		   dig=num%10;
		   sum=sum+(dig*dig*dig);
		   num = num/10;
	   }
	   if(sum == original)
	   System.out.println(original+ " is an armstrom number");
   else
	   System.out.println(original+ " is 'NOT' an armstrom number");
   }	   
}
class Hierarchical_inheritance1 extends Hierarchical_inheritance
{
	public void perfect(int num)
	{
	   	int sum=0;
		for(int i =1 ;i<=num/2;i++)
		{
			if(num % i == 0)
				sum=sum+i;
		}
		if (sum == num)
		{
			System.out.println(num+ " is a perfect number");
		}
		else
		{
			System.out.println(num+ "is 'NOT' a perfect number");
		}
	}
}
public class Hierarchical_inheritance2 extends Hierarchical_inheritance
{
	public void rev(int num)
	{
		int rem,rel=0;
		while(num!=0)
		{
		   rem=num%10;
		   rel = rel * 10 +rem;
		   num = num / 10;
		}
		System.out.println("Reverse'd number : " +rel);
	}
	public static void main(String[]args)
	{
	    	Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number to check :");
			
			int num=sc.nextInt();
			
			Hierarchical_inheritance1 obj1 = new Hierarchical_inheritance1();
			Hierarchical_inheritance2 obj2 = new Hierarchical_inheritance2();
			
			obj1.armstrom(num);
			obj1.perfect(num);
			
			obj2.armstrom(num);
			obj2.rev(num);
	}
}
