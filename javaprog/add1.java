import java.util.Scanner;
class add1
{
   public static void main(String[]args)
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter two number's:");

      int n1=sc.nextInt();
      int n2=sc.nextInt();

      int c=n1+n2;

      System.out.println("The addition of"+n1+"and"+n2+"is"+c);
    }
}