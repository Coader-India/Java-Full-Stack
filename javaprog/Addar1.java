import java.util.Scanner;
public class Addar1
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size =sc.nextInt();
		int[] arr=new int[size];
		System.out.println("Enter "+size+" element's:");
        for(int i=0;i<size;i++)
		{
           arr[i]=sc.nextInt();
		}			
		System.out.println("Enter'd array:");
		for(int i=0;i<size;i++)
		{
			System.out.println("arr["+i+"]="+arr[i]);
		}
		int sum=0;
		for(int i=0;i<size;i++)
		{
			if(arr[i] % 2 == 0)
			{
				sum+=arr[i];
			}
		}
		System.out.println("The addition of all the even elements from the array is : "+sum);
        int mult=1;
		for(int i=0;i<size;i++)
		{
			if(arr[i] % 2 != 0)
			{
				mult*=arr[i];
			}
		}
		System.out.println("The multiplication of all the odd elements from the array is : "+mult);
	}
}