import java.util.Scanner;
public class  Es1
{
	private int a,b,c;
	void add(int x,int y)
	{
		a=x;
		b=y;
		c=x+y;
	}
	void show()
	{
		System.out.println("The Addition of "+a+" and "+b+" is "+c);
	}
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter two no.");
		
		int i= sc.nextInt();
		int j= sc.nextInt();
	    
		Es1 obj = new Es1();
		obj.add(i,j);
		obj.show();
	    sc.close();
	}
}