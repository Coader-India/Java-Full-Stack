import java.util.*;
class Parent
{
	String name;
	int roll;
	char grd;
	public void accept()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your name and roll:");
		name = sc.nextLine();
		roll=sc.nextInt();
	    grd=sc.next().charAt(0);
	}
}
class Child extends Parent
{
	public void display()
	{
		System.out.println("Student's Details:");
		System.out.println("Name :"+name);
		System.out.println("Roll :"+roll);
		System.out.println("Grade:"+grd);
	}
}
public class Ch extends Child
{
    public static void main(String[] args)
	{   
        Ch obj = new Ch();
        obj.accept();
        obj.display();		
	}
}