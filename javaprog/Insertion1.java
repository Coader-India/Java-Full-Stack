import java.util.Scanner;
public class Insertion1
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size=sc.nextInt();
		
		int[] arr=new int[size];
		System.out.println("Enter "+size+" elements:");
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Entered array:");
		for(int i=0;i<size;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
		for(int i=1;i<size;i++)
		{
			int curr=arr[i];
			int prev=i-1;
			
			while(prev >= 0 && arr[prev] > curr)
			{
				arr[prev+1]=arr[prev];
				prev--;
			}
			arr[prev+1]=curr;
		}
		System.out.println("Sorted Array:");
		for(int i=0;i<size;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
		int st=0;
		int end=size-1;
		int found=0;
		System.out.println("Enter the number you want to search:");
		int target=sc.nextInt();
		while(st <= end)
		{
			int mid=(st+end)/2;
			if(target == arr[mid])
			{
				found++;
			System.out.println(target+" has beem found at index arr["+mid+"]");
			break;
			}
			else if(target > arr[mid])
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
			System.out.println(target+" is not present in the array");
		}
	}
}