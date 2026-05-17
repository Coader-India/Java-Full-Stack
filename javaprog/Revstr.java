import java.util.Scanner;
public class Revstr
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size=sc.nextInt();
		sc.nextLine();
		String[] arr= new String[size];
		System.out.println("Enter "+size+" Strings:");
		for(int i=0;i<size;i++)
		{
			arr[i]=sc.nextLine();
		}
		System.out.println("Reverse'd String:");
		for(int i=size-1;i>=0;i--)
		{
			System.out.print(arr[i]);
		}
	}
}