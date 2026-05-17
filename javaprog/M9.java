import java.util.*;
class In
{
    int num;
    public void In()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a number to check:");
        
        num=sc.nextInt();
    }
}
class Lo extends In
{
   int i;
   public void Loop()
   {
     for(i=1;i<=num;i++)
     
   }
}
class Ch extends Lo
{
    public void check()
    {
        if(num % i == 0)
    }
}
class Count extends Ch
{
    int flag =0;
    public void Fla()
    {
       flag ++;
    }
}
class Con extends Count
{
    public void Condition()
    {
       if(flag == 2)
       {
        System.out.println(num+" is a Prime number");
       }
       else
       {
        System.out.println(num+" is NOT a Prime number");
       }
    }
}
public class M9 extends Con
{
    public static void main(String[] args)
    {
        M9 obj = new M9();
        obj.In();
        obj.Loop();
        obj.check();
        obj.Fla();
        obj.Condition();
    }
}
