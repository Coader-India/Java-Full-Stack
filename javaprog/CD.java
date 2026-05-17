import java.util.Scanner;
public class CD
{
	int age;
	String name;
	CD()
	{
		
	}
	public static void main(String[] args)
	{
		CD obj1=new CD();
		obj1.name="Sagnik";
		obj1.age=19;
		CD obj2=new CD();
		obj2.name="Sayak";
		obj2.age=19;
		System.out.println("Student Details:");
		System.out.println("1. "+obj1.name+" | "+obj1.age);
		System.out.println("2. "+obj2.name+"  | "+obj2.age);
	}		
}