import java.util.Scanner;
public class CharAr2
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size=sc.nextInt();
		char[] arr = new char[size];
		char[] cpy = new char[size];
		System.out.println("Enter "+size+" charecter's:");
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.next().charAt(0); 
		}
		System.out.print("Reverse of ");
		for(int i=0;i<size;i++)
		{
		    System.out.print(arr[i]);
		}
		System.out.print(" is ");
		for(int i=size-1;i>=0;i--)
		{
			System.out.print( arr[i]);
		}
	}
}