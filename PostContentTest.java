// This is an automatic test to make sure the post content getter is working
public class PostContentTest
{
    public static void main(String[] args)
    {
        User user = new User("Tom", "Smith", 20, "UK","Gaming", "Pizza", "Breaking Bad", "Walter");

        Post post = new Post(user, null, "Hello everyone!");

        if (post.getContent().equals("Hello everyone!"))
        {
            System.out.println("TC-017 passed!");
        }
        else
        {
            System.out.println("TC-017 failed!");
        }
    }
}
