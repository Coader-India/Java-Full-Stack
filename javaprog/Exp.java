import java.util.Scanner;
public class Exp
{
   private String empName;
   private double empSal;
   
   public Exp(String empName,double empSal)
   {
	  this.empName=empName;
      this.empSal=empSal;	  
   }
   
   public void show()
   {
	   System.out.println("Employee Details:");
	   System.out.println("-----------------");
	   System.out.println("Name   :"+empName);
  	   System.out.println("Salary :"+empSal);
	   System.out.println("-----------------");
   }
   public static void main(String[] args)
   {
        Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name and salary of employee");
        String str=sc.nextLine();
        double sal=sc.nextDouble();

        Exp obj = new Exp(str,sal);
        obj.show();		
   }	   
}