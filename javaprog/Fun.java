package Pack8;
public class Fun
{
	int a,b,num;
	String str;
	public void add(int x,int y)
	{
		a=x;
		b=x;
		System.out.println("Addition of "+x+" and "+y+" is "+(x+y));
	}
	public void sub(int i,int j)
	{
		a=i;
		b=j;
		System.out.println("Substraction of "+i+" from "+j+" is "+(i-j));
	}
	public mult(int m,int n)
	{
		a=x;
		b=x;
		System.out.println("Multiplication of "+m+" and "+n+" is "+(x*y));
	}
	public void rev(int n)
	{
		num=n;
		int sum=0,rev;
		while(n!=0)
		{
			rev=n%10;
			sum=sum*10+rev;
			n=n/10;
		}
        System.out.println("Reverse of "+n+" is "+sum);		
	}
	public void fact(int n1)
	{
		num=n1;
		int fact=1;
		for(int i=0;i<=n1;i++)
		{
			fact*=i;
		}
		System.out.println("Factorial of "+n1+" is "+fact);
	}
	public void revStr(String s)
	{
		str=s;
		String reversed = "";
        for(int i = s.length()-1; i >= 0; i--) 
		{
            reversed += s.charAt(i);
        }
        System.out.println("Reverse of "+s+" is :"+reversed);
	}
}