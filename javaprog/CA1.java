import java.util.*;
public class CA1
{
  private int a,b,c;
  public void add(int x,int y)
  {
    a=x;
	b=y;
	c=x+y;
    System.out.println("The addition of "+a+" and "+b+" is "+c);
  }	  
  public static void main(String[] args)
  {
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter two integer's:");
	  
	  int i=sc.nextInt();
	  int j=sc.nextInt();
	  
	  CA1 obj = new CA1();
	  obj.add(i,j);
  }
}	