import java.util.*;
class Input
{
	int num;
   public void inp()
   {
	   Scanner sc= new Scanner(System.in);
	   System.out.println("Enter a number to check:");
	   
	   num = sc.nextInt();
   }
}
class Rev extends Input
{
  int rev,rel=0,cpy;
  public void reverse()
  {
	  cpy=num;
     while(cpy!=0)
	 {
		rev = cpy%10;
		rel = rel+(rev*rev*rev);
		cpy = cpy/10;
	 }
  }	  
}
class Chek extends Rev
{
	public void check()
	{
		if(rel==num)
		{
			System.out.println(num+" is an Armstrom number");
		}
		else
		{
		    System.out.println(num+" is 'NOT' an Armstrom number");
		}
	}
}
public class MMM extends Chek
{
	public static void main(String[] args)
	{
	   	MMM obj =new MMM();
		obj.inp();
		obj.reverse();
		obj.check();
	}
}