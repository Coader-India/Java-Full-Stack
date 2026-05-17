import java.util.*;
class KKR
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number's");
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		KKR obj = new KKR();
		obj.add(a,b);
		obj.sub(a,b);
		obj.multi(a,b);
		obj.div(a,b);
	}
	public void add(int x,int y)
	{
		System.out.println("The addition of "+x+" and "+y+" is "+(x+y));
	}
	public void sub(int m,int n)
	{
		System.out.println("The substraction of "+m+" and "+n+" is "+(m-n));
	}
	public void multi(int i,int j)
	{
	    System.out.println("The multiplication of "+i+" and "+j+" is "+(i*j));
	}
	public void div(int o,int p)
	{
        if(p != 0)  
          System.out.println("The division of "+o+" and "+p+" is "+(o/p));
          else
          System.out.println("Division by zero is not allowed");
    }
}