import java.util.Scanner;

class Single_Inheritance 
{

    void prime(int num) 
	{
        int flag = 0;

        for (int i = 1; i <= num; i++) 
		{
            if (num % i == 0) 
			{
                flag++;
            }
        }

        if (flag == 2)
            System.out.println(num + " is a Prime Number");
        else
            System.out.println(num + " is NOT a Prime Number");
    }
}

public class Single_Inheritance3 extends Single_Inheritance 
{

    void palin(int number) 
	{
        int original = number;
        int sum = 0, dig;

        while (number != 0) 
		{
            dig = number % 10;
            sum = sum * 10 + dig;
            number = number / 10;
        }

        if (sum == original)
            System.out.println(original + " is a Palindrome Number");
        else
            System.out.println(original + " is NOT a Palindrome Number");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        Single_Inheritance3 obj = new Single_Inheritance3();

        // Prime check from Parent
        obj.prime(num);

        // Palindrome check from Child
        obj.palin(num);
    }
}
