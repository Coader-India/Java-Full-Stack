package Pmr1;
import College.Pak1.Store;
import java.util.Scanner;
public class Details1
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter product name:");
		String na=sc.nextLine();
		System.out.println("Enter Product price:");
		int pr=sc.nextInt();
		
		Store obj = new Store();
		obj.inp(na,pr);
		obj.out();
	}
}