import java.util.Scanner;
class I1
{
   int a,b,c;
   public void input()
   {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter two numbers");

     a=sc.nextInt();
     b=sc.nextInt();
   }
}
public class Inh1 extends I1
{
    public void calcu()
    {
     c=a+b;
     System.out.println("The addition of "+a+" and "+b+" is "+c);
    }
    public static void main(String[] args)
    {
        Inh1 ob = new Inh1();
        ob.input();
        ob.calcu();
    }
}
