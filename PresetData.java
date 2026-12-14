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
        users.add(new User("SpongeBob", "SquarePants", 20, "Bikini Bottom", "Jellyfishing", "Krabby Patties", "The Office", "Dwight Schrute"));
        users.add(new User("Satoru", "Gojo", 28, "Japan", "Teaching", "Sweets", "Jujutsu Kaisen", "Yuji Itadori"));
        users.add(new User("Optimus", "Prime", 1000, "Cybertron", "Helping others", "Energon", "Transformers", "Bumblebee"));
        return users;
    }

    public static ArrayList<String> createPosts(ArrayList<User> users, User Myuser)
    {
        ArrayList<String> postPresets = new ArrayList<>();

        postPresets.add("Whats everyones favourite food?");
        postPresets.add("Anyone watching anything good?");
        postPresets.add("Whats everyone's plans for the weekend?");
        postPresets.add("Does anyone have any recommendations?");

        for(User user : users)
        {
            postPresets.add("Hot take, I hate " + user.getFname());
            postPresets.add("Does anyone agree that " + user.getCharacter() + " is the best?");
            postPresets.add("Greetings to those from " + user.getCountry() + "!");
            postPresets.add("All the uncs be " + user.getAge() + " saying they're still in their prime.");  
        }


        return postPresets;
    }

    public static ArrayList<Post> generatePosts(ArrayList<User> users, ArrayList<String> postPresets)
    {
        ArrayList<Post> posts = new ArrayList<>();
        Random random = new Random();

        if (users.size() < 2 || postPresets.isEmpty())
        {
            return posts;
        }

        for (User author : users)
        {
            for (int i = 0; i < 3; i++)
            {
                int presetNumber = random.nextInt(postPresets.size());

                User mentionedUser = null;

                // Check whether this is a user-specific post
                if (presetNumber >= 4)
                {
                    mentionedUser = users.get((presetNumber - 4) / 4);
                }

                // Don't allow users to mention themselves
                while (mentionedUser == author)
                {
                    presetNumber = random.nextInt(postPresets.size());

                    if (presetNumber >= 4)
                    {
                        mentionedUser = users.get((presetNumber - 4) / 4);
                    }
                    else
                    {
                        mentionedUser = null;
                    }
                }

                String content = postPresets.get(presetNumber);

                posts.add(new Post(author, mentionedUser, content));
            }
        }
        return posts;
    }

    public static ArrayList<String> createComments(ArrayList<User> users, User Myuser)
    {
        ArrayList<String> commentPresets = new ArrayList<>();

        commentPresets.add("Ts aint tuff");
        commentPresets.add("Ts is peak fr");
        commentPresets.add("Never let bro cook again");
        commentPresets.add("The confidence is impressive");

        for(User user : users)
        {
            commentPresets.add("@" + user.getFname() + " goofy ahh post");
            commentPresets.add("@" + user.getFname() + " the comments are better than the post");
            commentPresets.add("@" + user.getFname() + " bro");   
        }


        return commentPresets;
    }

    public static ArrayList<Comment> generateComments(ArrayList<User> users, ArrayList<String> commentPresets, User postAuthor)
    {
        ArrayList<Comment> comments = new ArrayList<>();
        Random random = new Random();

        if (users.isEmpty())
        {
            return comments;
        }

        // Generate 6 random comments per post (Change num to have more comments per post)
        for (int i = 0; i < 6; i++)
        {
            // Randomly select a comment preset
            int presetNumber = random.nextInt(commentPresets.size());

            User mentionedUser = null;

            // Check whether the preset mentions a user
            if (presetNumber >= 4)
            {
                int userIndex = (presetNumber - 4)/3;
                mentionedUser = users.get(userIndex);
            }

            User author;

            do
            {
                author = users.get(random.nextInt(users.size()));
            }
            while (author == postAuthor || (mentionedUser != null && author == mentionedUser));

            String content = commentPresets.get(presetNumber);
            comments.add(new Comment(author, mentionedUser, content));
        }
        return comments;
    }
}
