import java.util.Scanner;
class C1
{
    int a,b,c;
    public void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integer's:");
        a=sc.nextInt();
        b=sc.nextInt();  
    }
}
class C2 extends C1
{
    public void add()
    {
        c = a + b;
        System.out.println("The addition of "+a+ " and "+b+" is "+c);
    }
}
class C3 extends C1
{
    public void sub()
    {
        c = a - b;
        System.out.println("The Substraction of "+a+" and "+b+" is "+c);
    }
}
public class Hie1 
{ 
  public static void main(String[] args)
  {
    C2 ob1 = new C2();
    ob1.input();
    ob1.add();

    C3 ob2 = new C3();
    ob2.input();
    ob2.sub();
  }
}
