import java.util.Scanner;
class Single_inherit
{
	public void swap( int x,int y)
	{
		x = x+y;
		y=x-y;
		x=x-y;
		
		System.out.println("After Swapping: ");
		System.out.println("x = " +x+" y ="+y);
	}
}
public class Single_inherit1 extends Single_inherit
{
	int z;
	public void add(int x ,int y)
	{
		z=x+y;
		System.out.println("The addition of "+x+" and "+y+" is "+z);
	}
	public static void main(String []args)
	{
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter two number's");
	    
       int a=sc.nextInt();
       int b=sc.nextInt();

       Single_inherit1 obj =new Single_inherit1();

       obj.swap(a,b);
       obj.add(a,b);	   
	}
}+