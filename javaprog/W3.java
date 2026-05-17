import java.util.*;
class P1
{   
    int a,b;
    public void input()
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter two integer's:");

       a = sc.nextInt();
       b = sc.nextInt();
    }
}
class C1 extends P1
{
   int c;
   public void Add()
   {
      c = a + b;
      System.out.println("The Addition of "+a+" and "+b+" is "+c);
   }
}
class C2 extends P1
{
   int c;
   public void Sub()
   {
      c = a - b;
      System.out.println("The Substraction of "+a+" and "+b+" is "+c);
   }
}
public class W3
{
   public static void main(String[] args)
   {
     C1 obj1 = new C1();
     obj1.input();
     obj1.Add();

     C2 obj2 = new C2();
     obj2.input();
     obj2.Sub();
   }
}
