import java.util.*;
public class Stru
{
	Stru()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name:");
		String na=sc.nextLine();
		System.out.println("Enter your college name:");
		String cl=sc.nextLine();
		System.out.println("Enter your course name:");
		String co=sc.nextLine();
		System.out.println("Enter home town name:");
		String h=sc.nextLine();
		
		System.out.println("Student's Details:");
		System.out.println("Name     =" +na);
		System.out.println("College  =" +cl);
		System.out.println("Course   =" +co);
		System.out.println("Home Town=" +h);
		
		System.out.println(na.length());
		System.out.println(na.charAt(2));
		System.out.println(na.indexOf('a'));
	}
	public static void main(String[] arge)
	{
		Stru obj=new Stru();
	}
}
