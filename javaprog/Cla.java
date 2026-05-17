import java.util.*;
public class Cla
{
	String product;
	double price;
	Cla(String product,double	price)
	{
		this.price=price;
		this.product=product;
	}
	public void display()
	{
		System.out.println("Product :"+product);
		System.out.println("Price   :"+price);
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two product's name:");
		String st1=sc.nextLine();
		String st2=sc.nextLine();
		
		System.out.println("Enter the price of two products:");
		double pr1=sc.nextDouble();
		double pr2=sc.nextDouble();
		System.out.println("------------------");
		Cla ob1=new Cla(st1,pr1);
		ob1.display();
		System.out.println("------------------");
		Cla ob2=new Cla(st2,pr2);
		ob2.display();
	}
}