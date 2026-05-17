import java.util.Scanner;
class Switch
{
  public static void main(String[]args)
   {
      char ch;
      System.out.println("MENU");
      System.out.println("Press 'A' for Apple");
      System.out.println("Press 'B' for ball");
      System.out.println("Press 'C' for Cat");
      System.out.println("Press 'D' for Dog");
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter your choice:");
      
      ch=sc.next().charAt(0);

      switch(ch)
       {
          case 'A':
                 System.out.println("Apple");
                 break;
          case 'B':
                 System.out.println("Ball");
                 break;
          case 'C':
                 System.out.println("Cat");
                 break;
          case 'D':
                 System.out.println("Dog");
                 break;
          default:
                 System.out.println("invalid entry!!");
                 break;
       }
   }
}