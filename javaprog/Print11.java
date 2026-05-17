import java.util.*;
class Inherit
{
	int n;
	int[] arr;
	public void take_inp()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of element's:");
		n=sc.nextInt();
		
		arr=new int[n];
		System.out.println("Enter "+n+"element's:");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter'd number's in an array:");
		for(int i=0;i<n;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
	}
}
class Inherit1 extends Inherit
{
	public void sort()
	{
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1-i;j++)
			{
			   if(arr[j]>arr[j+1])
			   {  
				  int temp=arr[j];
				  arr[j]=arr[j+1];
				  arr[j+1]=temp;
			   }
			}
		}
	}
}
class Inherit2 extends Inherit1
{
	public void display()
	{
		System.out.println("Sorted Array:");
		for(int i=0;i<n;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
	}
}
class Inherit3 extends Inherit2
{
	int target;
	public void target()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter The number you want to search:");
		target=sc.nextInt();
	}
}
class Inherit4 extends Inherit3
{
	int found=0;
	public void search()
	{
	   for(int i=0;i<n;i++)
	   {
		  if(arr[i]==target)
		  {
		    found=1;
		    break;
		  }
	   }
   }
}
class Inherit5 extends Inherit4
{
	public void check()
	{
		if(found==1)
		{
			System.out.println(target+" has been found");
		}
		else
		{
			System.out.println(target + " has 'NO' existance!");
		}
	}
}
public  class Print11
{
	public static void main(String[] args)
	{
	    	Inherit5 obj=new Inherit5();
			obj.take_inp();
			obj.sort();
			obj.display();
			obj.target();
			obj.search();
			obj.check();
	}
}