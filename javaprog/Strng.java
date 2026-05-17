import java.util.Scanner;
public class Strng
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		
		String str=sc.nextLine();
		System.out.println("Enter'd string          : "+str);
		System.out.println("Length of the string    : "+str.length());
		System.out.println("Charecter at index 3    : "+str.charAt(3));
		System.out.println("Index Position of 'k' is: "+str.indexOf('k'));
	}
}