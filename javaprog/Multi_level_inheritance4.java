import java.util.Scanner;
class Multi_level_inheritance
{
    	public void GCD(int x,int y)
		{
			int c=x;
			int d=y;
			while(x!=y)
			{
			   if(x>y)
			   
                   x = x - y;
				   else
				   y = y -x;	   
			   
			}
			System.out.println("The GCD of  " +c+ " and " +d+ " is " +x);
		}
}
class Multi_level_inheritance1 extends Multi_level_inheritance
{
	 int gcd,lcm;
	public void  LCM(int x, int y)
	{
		int m = x;
		int n= y;
		while(x!=y)
			{
			   if(x>y)
			   
                   x = x - y;
				   else
				   y = y -x;	   
			   
			}
			gcd = x;
			lcm=(m*n)/gcd;
			System.out.println("The LCM of   " +m+  " and "  +n+  " is "  +lcm);
			
	}
}
class Multi_level_inheritance2 extends Multi_level_inheritance1
{
	public void swap(int x, int y)
	{
		x = x + y;
		y = x - y;
		x = x - y;
		System.out.println("After swapping :");
		System.out.println("x = " +x);
		System.out.println("y = " +y);
	}
}
class Multi_level_inheritance3 extends Multi_level_inheritance2
{
	int z;
	public void add(int x,int y)
	{
		z=x+y;
		System.out.println("The addition of " +x+ " and " +y+ " is " +z);
	}
}
public class Multi_level_inheritance4 extends Multi_level_inheritance3
{
     int z;
	 public void sub(int x, int y)
	 {
		 z = x - y;
		 System.out.println("The substrction of  " +x+ " and" +y+ " is :" +z);
	 }
	public static void main(String[]args)
	{
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number's to perform the operations : ");
		
		a=sc.nextInt();
		b=sc.nextInt();
		
		Multi_level_inheritance4 obj = new Multi_level_inheritance4();
	
	     obj.GCD(a,b);
		 obj.LCM(a,b);
		 obj.swap(a,b);
		 obj.add(a,b);
		 obj.sub(a,b);
	}
}

