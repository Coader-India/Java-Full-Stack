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
        arr=new int[n];	
	}
}
class Child1 extends Parent
{
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter "+n+" elements[Suffled]");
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
		System.out.println("Enter'd array elements:");
		for(int i=0;i<n;i++)
		{
			System.out.println("arr["+i+"] = "+arr[i]);
		}
	}
}
class Child3 extends Child2
{
	int temp,curr,prev;
	public void sort()
	{
		for(int i=1;i<n;i++)
		{
			curr=arr[i];
			prev=i-1;
			while(prev >= 0 && arr[prev] > curr)
			{
				arr[prev+1]=arr[prev];
				prev=prev-1;
			}
			arr[prev+1]=curr;
		}
	}
}
class Child4 extends Child3
{
	public void  display()
	{
		System.out.println("Sorted array:");
		for(int i=0;i<n;i++)
		{
			System.out.println("arr["+i+"] = "+arr[i]);
		}
	}
}
class Child5 extends Child4
{
	int tar;
	public void target()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number you want to search");
		tar=sc.nextInt();
	}
}
class Child6 extends Child5
{
	int st,end,mid,found;
	public void search()
	{
		st=0;
		end=n-1;
		found=0;
		while(st <= end)
		{
		   mid=(st+end)/2;
		   if(tar == arr[mid])
		   {
			   System.out.println(tar+" has been found ar index arr["+mid+"]");
			   found=found+1;
			   break;
		   }
		   else if(tar > arr[mid])
		   {
			   st=mid+1;
		   }
		   else
		   {
			   end=mid-1;
		   }
		}
		if(found == 0)
		{
			System.out.println(tar+" has no existance");
		}
	}
}
public class Dr extends Child6
{
	public static void main(String[] args)
	{
		Dr obj = new Dr();
		obj.size();
		obj.accept();
		obj.disply();
		obj.sort();
		obj.display();
		obj.target();
		obj.search();
	}
}