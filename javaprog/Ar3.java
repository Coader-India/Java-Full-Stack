import java.util.Scanner;
class Ar3
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the size of the array");
	 int size=sc.nextInt();
	 int[] arr=new int[size];
	 System.out.println("Enter "+size+" elements");
	 for(int i=0;i<size;i++)
	 {
	    arr[i]=sc.nextInt();
	 }
	 System.out.println("Entered elements");
	 for(int i=0;i<size;i++)
	 {
	   System.out.println(arr[i]+" ");
	 }
   }
}