class Parent
{
	public void show()
	{
	   System.out.println("I am the Parent Class");
	}
}
public class Inht extends Parent
{
	public void display()
	{
		System.out.println("I am the base class");
	}
	public static void main(String[] args)
	{
	    Inht obj = new Inht();
        obj.show();
        obj.display();		
	}
}