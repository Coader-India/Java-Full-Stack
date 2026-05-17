package Package2;
import Package.Add;
import java.util.Scanner;
public class Use
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two integer's:");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		Add obj = new Add();
		obj.inp(m,n);
		obj.out();
	}
}