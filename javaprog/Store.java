package College.Pak1;
public class Store
{
	String name;
	double price;
	public void inp(String n,double p)
	{
		name=n;
		price=p;
	}
	public void out()
	{
		System.out.println("Product Details:");
		System.out.println("-----------------");
		System.out.println("Product : "+name);
		System.out.println("Price   : "+price);
	}
}