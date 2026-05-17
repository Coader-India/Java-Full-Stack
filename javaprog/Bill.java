import java.util.Scanner;
class Product 
{
	int productId;
	String productname;
	int price;
	void showProductDetails()
	{
		System.out.println("Product Details:");
		System.out.println("ID    :"+productId);
		System.out.println("Name  :"+productname);
		System.out.println("Prics :Rs"+price);
	}
}
class Customer
{
	int customerid;
	String customerName;
	void showCustomerDetails()
	{
		System.out.println("Customer Details:");
		System.out.println("ID  : "+customerid);
		System.out.println("Name: "+customerName);
	}
}
class Card
{
	Product p1;
	Product p2;
	Product p3;
	int calculateTotal()
	{
	  return p1.price+p2.price+p3.price;
	}
	void showCartItems()
	{
      System.out.println("Product in Card:");
	  
	    p1.showProductDetails();
        p2.showProductDetails();
        p3.showProductDetails();
	}
}
public  class Bill
{
	C
	public static void main(String[] args)
	{
	  
	
	  Customer obj = new Customer("Sagnik",101);
	  showCustomerDetails();
	  
	  Card ob = new Card();
	  
	}
}