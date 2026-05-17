import java.util.Scanner;
class Inherit
{
	int num;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check:");
		num=sc.nextInt();
	}
}
class Inherit1 extends Inherit
{
	int i,flag=0;
	public void loop()
	{
	  for(i=1;i<=num;i++)
	  {
		  if(num%i==0)
		  {
			  flag++;
		  }
	  }
	}
}
class Inherit2 extends Inherit1
{
	public void check()
	{
		if(flag==2)
		{
			System.out.println(num+" is a Prime Number");
		}
		else
		{
			System.out.println(num+" is 'NOT' a Prime Number");
		}
	}
}
class Inherit3 extends Inherit2
{
	public void inc()
	{
		if(flag != 2)
		{
			num++;
			while(true)
			{
				flag=0;
				for(i=1;i<=num;i++)
				{
					if(num % i == 0)
					{
						flag++;
					}
				}
				if(flag == 2)
				{
					System.out.println("Next Prime Number is: "+num);
					break;
				}
				num++;
			}
		}

	}
}
public class GHH extends Inherit3
{
	public static void main(String[] args)
	{
		GHH obj = new GHH();
		obj.accept();
		obj.loop();
		obj.check();
		obj.inc();
	}
}
