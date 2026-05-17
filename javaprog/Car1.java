import java.util.*;
public class Car1
{
	int ModelYear;
	int ModelNumber;
	String ModelName;
	
	Car1(int year,int number,String name)
	{
	   ModelYear   = year;
	   ModelNumber = number;
	   ModelName   = name;
	}
	
	public static void main(String[] args)
	{
		System.out.println("Car Details");
		Car1 c1 = new Car1(1999,1424,"Swift Dezire");
		Car1 c2 = new Car1(1898,8966,"XUV 7OO");
		Car1 c3 = new Car1(1892,8720,"TATA Harrier EV");
		Car1 c4 = new Car1(1982,8927,"BMW 7i");
		Car1 c5 = new Car1(1765,9897,"Hundai Amaze");
		
		System.out.println(c1.ModelYear+" "+c1.ModelNumber+" "+c1.ModelName);
		System.out.println(c2.ModelYear+" "+c2.ModelNumber+" "+c2.ModelName);
		System.out.println(c3.ModelYear+" "+c3.ModelNumber+" "+c3.ModelName);
		System.out.println(c4.ModelYear+" "+c4.ModelNumber+" "+c4.ModelName);
		System.out.println(c5.ModelYear+" "+c5.ModelNumber+" "+c5.ModelName);
		
	}
}