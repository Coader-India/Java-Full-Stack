class Un
{
  public static void main(String[] args)
  {
	try
	{
      System.out.println("Sagnik");
      System.out.println(10/0);
      System.out.println("Hi");
	}
    catch(Exception e)
	{
      System.out.println("A number can't be divided by zero");
	}		
  }
}