import java.util.*;
class C1
{
	String name;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Name");
		
		name= sc.nextLine();
	}
}
class C2 extends C1
{
    int len;
	public void measure()
	{
		len=name.length();
		System.out.println("Lengeth : "+name);
	}
}
class C3 extends C2
{
	public void index()
	{
		System.out.println("Index of 's' is = "+(name.indexOf('S')));
	}
}
class C4 extends C3
{
	public void charecter()
	{
	    System.out.println("Charecter present at 2nd position is ="+(name.charAt(2)));	
	}
}
public class Cm5 extends C4
{
	public static void main(String[] args)
	{
	   Cm5 obj = new Cm5();
       obj.accept();
       obj.measure();
       obj.index();
       obj.charecter();	   
	}
}