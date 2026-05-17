import java.util.Scanner;
class Swi
{
	void main(String[]args)
	{
		int ch,n1,n2,st;
		System.out.println("MENU");
		System.out.println("1.Addition");
	    System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
		System.out.println("4.Division");
		Scanner sc = new Scanner(system.in);
		System.out.println("Enter your choice:");
		
		ch=sc.nextInt();
		
		switch(ch)
		{
			case 1:
			             Scanner ob1=new Scanner(System.in);
			            System.out.println("Enter two number's:");
						n1 = ob1.nextInt();
						n2 = ob1.nextInt();
						
						st = n1 + n2;
						System.out.println("The addition of"+n1+"and"+n2+"is"+st);
						break;
			case 2:
			            Scanner ob2=new Scanner(System.in);
			            System.out.println("Enter two number's:");
						n1 = ob2.nextInt();
						n2 = ob2.nextInt();
						
						st = n1 - n2;
						System.out.println("The substraction of"+n1+"and"+n2+"is"+st);
						break;
			case 3:
                        Scanner ob3=new Scanner(System.in);
			            System.out.println("Enter two number's:");
						n1 = ob3.nextInt();
						n2 = ob3.nextInt();
						
						st = n1 * n2;
						System.out.println("The multiplication of"+n1+"and"+n2+"is"+st);
						break;			
			 case 4:
			             Scanner ob4=new Scanner(System.in);
			            System.out.println("Enter two number's:");
						n1 = ob4.nextInt();
						n2 = ob4.nextInt();
						
						st = n1 / n2;
						System.out.println("The division of"+n1+"by"+n2+"is"+st);
						break;
			 default:
                         System.out.println("Invalid choice");
                         break;				 
						      
		}                      
	}                          
}                              