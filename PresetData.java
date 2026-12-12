import java.util.ArrayList;
import java.util.Random;

public class PresetData 
{
    public static ArrayList<User> createUsers()
    {
        ArrayList<User> users = new ArrayList<>();

        users.add(new User("Harry", "Potter", 18, "UK", "Quidditch", "Chicken", "Doctor Who", "The Doctor"));
        users.add(new User("Marinette", "Dupain-Cheng", 14, "France", "Sewing", "Macrons", "Spiderman", "Peter Parker"));
        users.add(new User("Kazuma", "Kiryu", 37, "Japan", "Pocket Circuit", "Ramen", "Jojo", "Jonathan"));
        users.add(new User("Mary", "Poppins", 29, "UK", "Hiking", "Cake", "Peter Pan", "Wendy"));

        return users;
    }

    public static ArrayList<String> createPosts(ArrayList<User> users, User Myuser)
    {
        users.add(Myuser);
        ArrayList<String> postPresets = new ArrayList<>();

        postPresets.add("Whats everyones favourite food?");

        for(User user : users)
        {
            postPresets.add("Hot take, I hate " + user.getFname());   
        }


        return postPresets;
    }

    public static ArrayList<Post> generatePosts(ArrayList<User> users, ArrayList<String> postPresets)
    {
        ArrayList<Post> posts = new ArrayList<>();
        Random random = new Random();

        if (users.isEmpty())
        {
            return posts;
        }


        for(String content : postPresets)
        {
            User author = users.get(random.nextInt(users.size()));
            posts.add(new Post(author, content));
        }

        return posts;
    }
}
