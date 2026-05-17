import java.util.Scanner;
public class CA6
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		
		String name=sc.nextLine();
		
		System.out.println("Name                    : "+name);
		System.out.println("Length                  : "+(name.length()));
		System.out.println("Charecter at position 2 : "+(name.charAt(2)));
		System.out.println("Position of n           : "+(name.indexOf('n')));
	}
}
