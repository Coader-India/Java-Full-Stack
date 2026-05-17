import java.util.*;
public class Bike
{
	String BikeBrand;
	String BikeModel;
	
	Bike()
	{
	   BikeBrand = "Royal Enfield";
       BikeModel = "Meteor 350";
	   System.out.println(BikeBrand+"||"+BikeModel);
        	   
	}
	public static void main(String[] args)
	{
	   Bike obj = new Bike();	   
	}
}