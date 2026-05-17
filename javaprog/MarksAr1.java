import java.util.Scanner;
public class MarksAr1
{
	public static char grade(int marks)
	{
		if(marks >= 90)
		{
			return 'A';
		}
		else if(marks >= 75)
		{
			return 'B';
		}
		else if(marks >= 50)
		{
			return 'C';
		}
		else
		{
			return 'F';
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of student's marks you want to insert:");
		int size=sc.nextInt();
		int[] marks = new int[size];
		String[] name= new String[size];
		sc.nextLine();
		
		System.out.println("Enter the initial name  of "+size+" students :");
		for(int i=0;i<size;i++)
		{
			name[i]=sc.next();
		}
		System.out.println("Enter the marks of the above enter'd students in percentage (%):");
		for(int i=0;i<size;i++)
		{
			marks[i]=sc.nextInt();
		}
		System.out.println("Student Detail's:");
		System.out.println("-------------------------------------");
		System.out.printf("%-8s %-15s %-10s %-10s\n", "Sl No.", "Name", "Marks(%)","Grade"); 
		for(int i=0;i<size;i++)
		{
			System.out.printf("%-8d %-15s %-10d %-10c\n",(i + 1), name[i], marks[i],grade(marks[i]));
	
		}
        int count=0;
		for(int i=0;i<size;i++)
		{
			if(marks[i] <= 40)
			{
			    count++;
			}
		}
		System.out.println("Numbers of student failed in the examination is:"+count);
		System.out.println("=====================================");
		System.out.println("Name of "+count+" students who failed in the exam are:");
		
		if(count > 0)
		{
		 for(int i=0;i<size;i++)
		 {
			if(marks[i] <= 40)
			{
				if(count  == 1)
				{					
			      System.out.println(name[i]+" ");
				}
				else
				{
					System.out.print(name[i]+",");
				}
			}
		  }
		}
		else
		{
			System.out.println("No students Failed");
		}
	}
}
