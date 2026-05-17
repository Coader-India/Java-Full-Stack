package org.hospital.mission.ent;
public class Deta
{
	String name;
	int age;
	double weight;
	public void scan(String n,int a,double w,String p)
	{
		name=n;
		age=a;
		weight=w;
	}
	public void solu()
	{
		System.out.println("Patient Details:");
		System.out.println("__________________");
		System.out.println("Name    : "+name);
		System.out.println("Age     : "+age);
		System.out.println("Weight  : "+weight);
		System.out.println("__________________");	
	}
}