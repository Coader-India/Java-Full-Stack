import java.util.Scanner;
public class CharAr1
{
   public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
	  System.out.println("Enter Size of the array:");
	  int size=sc.nextInt();
	  char[] arr=new char[size];
	  System.out.println("Enter "+size+" charecter's:");
	  for(int i=0;i<size;i++)
	  {
		  arr[i]=sc.next().charAt(0);
	  }
	  System.out.println("Enter'd charecters are:");
	  for(int i=0;i<size;i++)
	  {
		  System.out.print(arr[i]);
	  }
   }	   
}