import java.util.Scanner;
class Inherit1
{
	int num;
	public void accept()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to check:");
		num=sc.nextInt();
	}
}
public class JFF extends Inherit1
{
   int rev,sum=0,cpy;
   public void check()
   {
     cpy=num;
	 while(cpy!=0)
	 {
		rev=cpy%10;
		sum=sum*10+rev;
		cpy/=10;
	 }
	 if(num==sum)
	 {
		 System.out.println("Palindrom Number");
	 }
	 else
	 {
		 System.out.println("Not Palindriom Number");
	 }
   }	   
   public static void main(String[] args)
   {
	   JFF obj=new JFF();
	   obj.accept();
	   obj.check();
   }
}
