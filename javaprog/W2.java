import java.util.*;
class In
{
    int a,b;
    public void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two integer's");
        a=sc.nextInt();
        b=sc.nextInt();
    }
}
class Ad extends In
{
    int c;
   public void add()
   {
      c = a + b;
   }
}
class Di extends Ad
{
   public void display()
   {
     System.out.println("The addition of "+a+ " and "+b+" is "+c);
   }
}
public class W2 extends Di
{
   public static void main(String[] args)    
   {
     W2 obj = new W2();
     obj.input();
     obj.add();
     obj.display();
   }
}
