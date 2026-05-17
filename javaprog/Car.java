import java.util.*;
public class Car
{
	int modelYear;
	String modelName;
	
	public Car(int year,String name)
	{
		modelYear = year;
		modelName = name;
	}
	public static void main(String[] args)
	{
		Car c1 = new Car(1969,"TATA");
		Car c2 = new Car(1971,"Maruti");
		Car c3 = new Car(1985,"Mahindra");
		
		System.out.println(c1.modelYear + " " +c1.modelName);
		System.out.println(c2.modelName + " " +c2.modelName);
		System.out.println(c3.modelName + " " +c3.modelName);
	}
}