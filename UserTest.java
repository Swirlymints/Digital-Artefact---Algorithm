// This is an automatic test to make sure the user first name getter is working
public class UserTest
{
    public static void main(String[] args)
    {
        User user = new User("Tom", "Smith", 20, "UK","Gaming", "Pizza", "Breaking Bad", "Walter");

        if (user.getFname().equals("Tom"))
        {
            System.out.println("Test passed!");
        }
        else
        {
            System.out.println("Test failed!");
        }
    }
}
