import java.util.Scanner;
class Parent
{
   int arr[]={5,3,2,1,4},n=5;
   public void display()
   {
	   for(int i=0;i<n;i++)
	   {
		   System.out.println("arr["+i+"] ="+arr[i]);
	   }
   }
}
class Child1 extends Parent
{
	int tar;
	public void target()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number you want to search:");
		tar=sc.nextInt();
	}
}
class Child2 extends Child1
{
	int found=0;
	public void check()
	{
		for(int i=0;i<n;i++)
		{
			if(arr[i] == tar)
			{
				System.out.println(tar+" has been found at index arr["+i+"]");
				found=found+1;
				break;
			}
		}
		if(found == 0)
		{
			System.out.println(tar+" has no existance");
		}
	}
}
public class KIO extends Child2
{
	public static void main(String[] args)
	{
		KIO obj = new KIO();
		obj.display();
		obj.target();
		obj.check();
	}
}