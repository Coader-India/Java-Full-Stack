import java.util.Scanner;
public class India
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		
		String str=sc.nextLine();
		System.out.println("String :"+str);
		System.out.println(str.length());
		System.out.println(str.charAt(2));
		System.out.println(str.indexOf('a'));
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str.concat(" Programming"));
		System.out.println(str.replace('J','k'));
	}
}