import java.util.*;
class K2
{
    int a,b;
   public void input()
   {
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter two numbers:");
         a=sc.nextInt();
         b=sc.nextInt();
   }
}
public class W1 extends K2
{
    public void add()
    {
        int c = a+b;
        System.out.println("The addition of "+a+" and "+b+" is "+c);
    }
   public static void main(String[] args)
    {
        W1 obj = new W1();
        obj.input();
        obj.add();
    }
}