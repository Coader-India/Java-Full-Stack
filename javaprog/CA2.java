import java.util.*;
public class CA2
{
	CA2()
	{
       Scanner sc= new Scanner(System.in);
	   System.out.println("Enter  6 integers to find average:");
	   
	   int n1=sc.nextInt();
	   int n2=sc.nextInt();
	   int n3=sc.nextInt();
	   int n4=sc.nextInt();
	   int n5=sc.nextInt();
	   int n6=sc.nextInt();
	   
	   double avg = (n1+n2+n3+n4+n5+n6)/6.0;
	   System.out.println("The average of 6 integer's is : "+(int)avg);
	}
	public static void main(String[] args)
	{
		CA2 obj = new CA2();
	}
}