class Trunk
{
   public static void main(String[]args)
   {
	   int num,rem,sum;
	   sum=0;
	   num=127;
		int original = num;
		while(num!=0)
		{
			rem=num%10;
			sum=sum*10+rem;
			num=num/10;
		}
		if(sum>original)
		{
		System.out.println(original+"is a trunk number");
		}
		else
		{
		System.out.println(original+"is 'NOT' trunk number");
		}			
   }	
   
}