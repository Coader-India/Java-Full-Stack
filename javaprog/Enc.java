import java.util.Scanner;

public class Enc 
{
    private int a,b,c;
    void add(int x,int y)
    {
        a=x;
        b=y;
        c=x+y;
    }
    void display()
    {
      System.out.println("The addition of "+a+" and "+b+" is "+c);
    }
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter two number");

     int x=sc.nextInt();
     int y=sc.nextInt();

     Enc obj=new Enc();
     obj.add(x,y);
     obj.display();
   }    
}
