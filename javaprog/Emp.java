import java.util.Scanner;

public class Emp
{
    // Stored user data (simulating database)
    static String[] usernames = {"sagnik_24", "admin", "user1"};
    static String[] passwords = {"1234", "admin123", "pass1"};

    // Method to check login
    public static boolean authenticate(String user, String pass)
    {
        for(int i = 0; i < usernames.length; i++)
        {
            if(user.equalsIgnoreCase(usernames[i]) && pass.equals(passwords[i]))
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int attempts = 3;

        while(attempts > 0)
        {
            System.out.println("Enter Username:");
            String user = sc.nextLine();

            System.out.println("Enter Password:");
            String pass = sc.nextLine();

            if(authenticate(user, pass))
            {
                System.out.println("✅ Login Successful");
                break;
            }
            else
            {
                attempts--;
                System.out.println("❌ Invalid Credentials. Attempts left: " + attempts);
            }
        }

        if(attempts == 0)
        {
            System.out.println("🔒 Account Locked");
        }

        sc.close();
    }
}