import java.util.*;
class In
{
    int num;
    public void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check :");
        num=sc.nextInt();
    }
}
class Lo extends In
{
    int flag=0;
    public void loop()
    {
        for(int i=1;i<=num;i++)
        {
            if(num % i == 0)
            {
               flag++;
            }
        }
    }
}
class Ch extends Lo
{
    public void  check()
    {
        if(flag==2)
        {
            System.out.println(num+" is a prime number");
        }
        else
        {
            System.out.println(num+ " is NOT a prime number");
        }
    }
}
public class Multi4 extends Ch 
{
    public static void main(String[] args)
    {
        Multi4 obj = new Multi4();
        obj.input();
        obj.loop();
        obj.check();
    }
}
