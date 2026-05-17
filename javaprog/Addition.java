package org.hospital.mission.ent;
public class Prob
{
	String name;
	int age;
	double weight;
	String prob;
	public void scan(String n,int a,double w,String p)
	{
		name=n;
		age=a;
		weight=w;
		prob=p;
	}
	public void solu()
	{
		System.out.println("Patient Details:");
		System.out.println("__________________");
		System.out.println("Name    : "+name);
		System.out.println("Age     : "+age);
		System.out.println("Weight  : "+weight);
		System.out.println("Problem : "+prob);
		System.out.println("__________________");	
	}
}