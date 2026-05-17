import java.util.*;

class Name1 
{
    public void accept(String x) 
	{
        System.out.println("Hello, " + x + " !");
    }
}

class Name2 extends Name1
 {
    public void roll(int y)
	{
        System.out.println("Roll : " + y);
    }
}

class Name3 extends Name2 
{
    public void Dept(String z)
	{
        System.out.println("Dept. : " + z);
    }
}

class Name4 extends Name3 
{
    public void year(int m) 
	{
        System.out.println("Year : " + m);
    }
}

public class Name5 extends Name4 
{
    public void ht(String h)
	{
        System.out.println("I am from " + h);
    }

    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your roll:");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Dept:");
        String dept = sc.nextLine();

        System.out.println("Enter your joining year:");
        int year = sc.nextInt();
        sc.nextLine(); 

        System.out.println("Where are you from?");
        String place = sc.nextLine();

      
        Name5 obj = new Name5();
        obj.accept(name);
        obj.roll(roll);
        obj.Dept(dept);
        obj.year(year);
        obj.ht(place);
    }
}