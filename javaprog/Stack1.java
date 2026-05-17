import java.util.Scanner;
class Parent
{
	int n;
	int arr[];
	public void size()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		n=sc.nextInt();
		arr= new int[n];
	}
}
class Child1 extends Parent
{
	public void accept()
	{
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter "+n+" elements:");
      for(int i=0;i<n;i++)
      {
	     arr[i]=sc.nextInt();
      }
    } 	 
}
class Child2 extends Child1
{
	public void disply()
	{
		System.out.println("Enter'd array:");
		for(int i = 0;i<n;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
	}
}
class Child3 extends Child2
{
	int temp,si;
	public void sort()
	{
       for(int i=0;i<n-1;i++)
	   {
		   si=i;
		   for(int j=i+1;j<n;j++)
		   {
			   if(arr[j] < arr[si])
			   {
				   si=j;
			   }
		   }
		   temp=arr[i];
		   arr[i]=arr[si];
		   arr[si]=temp;
	   }
	}
}
class Child4 extends Child3
{
	public void display()
	{
		System.out.println("Sorted array:");
		for(int i=0;i<n;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
	}
}
public class Stack1 extends Child4
{
	public static void main(String[] args)
	{
		Stack1 obj = new Stack1();
		obj.size();
		obj.accept();
		obj.disply();
		obj.sort();
		obj.display();
	}
}