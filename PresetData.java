import java.util.ArrayList;
import java.util.Random;

public class PresetData 
{
    public static ArrayList<User> createUsers()
    {
        ArrayList<User> users = new ArrayList<>();

        users.add(new User("Harry", "Potter", 18, "UK", "Quidditch", "Chicken", "Doctor Who", "The Doctor"));
        users.add(new User("Marinette", "Dupain-Cheng", 14, "France", "Sewing", "Macrons", "Spiderman", "Peter Parker"));
        users.add(new TrollAccount("Tom", "Troll", 25, "UK","Arguing", "Pizza", "Breaking Bad", "Walter White"));
        users.add(new User("Kazuma", "Kiryu", 37, "Japan", "Pocket Circuit", "Ramen", "Jojo", "Jonathan"));
        users.add(new User("Mary", "Poppins", 29, "UK", "Hiking", "Cake", "Peter Pan", "Wendy"));
        users.add(new TrollAccount("Shrek", "Swamp", 40, "Swamp","Onions", "Donkey", "Puss in Boots", "Shrek"));
        users.add(new User("SpongeBob", "SquarePants", 20, "Bikini Bottom", "Jellyfishing", "Krabby Patties", "The Office", "Dwight Schrute"));
        users.add(new User("Satoru", "Gojo", 28, "Japan", "Teaching", "Sweets", "Jujutsu Kaisen", "Yuji Itadori"));
        users.add(new User("Optimus", "Prime", 1000, "Cybertron", "Helping others", "Energon", "Transformers", "Bumblebee"));
        users.add(new TrollAccount("Karen", "Complainer", 35, "USA","Arguing online", "Cold pizza", "Reality TV", "The Joker"
));
        return users;
    }

    //Contains all the comments that can appear under a post
    public static ArrayList<String> createPosts(ArrayList<User> users, User Myuser)
    {
        ArrayList<String> postPresets = new ArrayList<>();

        // General posts
        postPresets.add("Whats everyones favourite brainrot?");
        postPresets.add("Who killed Biggie Cheese?");
        postPresets.add("Whats everyone's plans for the Miku concert?");
        postPresets.add("Triple T wont let me hit :(");

        //Personalised posts
        for(User user : users)
        {
            postPresets.add("Hot take, I hate " + user.getFname());
            postPresets.add("Does anyone agree that " + user.getCharacter() + " is the best?");
            postPresets.add("Greetings to those from " + user.getCountry() + "!");
            postPresets.add("I've been getting really into " + user.getHobby() + " lately.");
            postPresets.add("People who still watch " + user.getShow() + " need to get some help.");
            postPresets.add("All the uncs be " + user.getAge() + " saying they're still in their prime.");  
        }

        // troll posts
        postPresets.add("I woke up today and chose violence.");
        postPresets.add("I voted for Trump.");


        return postPresets;
    }

    //This is how the posts + comments will be printed in the console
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
                int presetNumber;

                if (author instanceof TrollAccount)
                {
                    presetNumber = random.nextInt(postPresets.size());
                }
                else
                {
                    presetNumber = random.nextInt(postPresets.size() - 2);;
                }

                User mentionedUser = null;

                // Check whether this is a user-specific post
                if (presetNumber >= 4 && presetNumber < 4 + (users.size() * 6))
                {
                    mentionedUser = users.get((presetNumber - 4) / 6);
                }

                //Change top and first if general posts are added, change the latter if mentioned posts are added

                // Don't allow users to mention themselves
                while (mentionedUser == author)
                {
                    if (author instanceof TrollAccount)
                    {
                        presetNumber = random.nextInt(postPresets.size());
                    }
                    else
                    {
                        presetNumber = random.nextInt(postPresets.size() - 2);
                        // Makes sure normal users can get access to troll posts
                    }

                    mentionedUser = null;

                    // Skips the 4 general presets, then calculates which user's group of 6 personalised posts was selected
                    if (presetNumber >= 4 && presetNumber < 4 + (users.size() * 6))
                    {
                        mentionedUser = users.get((presetNumber - 4) / 6);
                    }
                }

                String content = postPresets.get(presetNumber);

                posts.add(new Post(author, mentionedUser, content));
            }
        }
        return posts;
    }

    // All the possible comments that can appear under a post
    public static ArrayList<String> createComments(ArrayList<User> users, User Myuser)
    {
        ArrayList<String> commentPresets = new ArrayList<>();

        // general comments
        commentPresets.add("Ts aint tuff");
        commentPresets.add("Ts is peak fr");
        commentPresets.add("Never let bro cook again");
        commentPresets.add("The confidence is impressive");

        // personalised comments
        for(User user : users)
        {
            commentPresets.add("@" + user.getFname() + " goofy ahh post");
            commentPresets.add("@" + user.getFname() + " the comments are better than the post");
            commentPresets.add("@" + user.getFname() + " bro");   
        }

        // troll comments
        commentPresets.add("Imagine posting this");
        commentPresets.add("No one asked for this btw.");
        commentPresets.add("Bot");


        return commentPresets;
    }

    // prints 6 comments under a post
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
            int presetNumber = 0;
            User mentionedUser = null;
            User author;

            do
            {
                author = users.get(random.nextInt(users.size()));

                if (author instanceof TrollAccount)
                {
                    presetNumber = random.nextInt(commentPresets.size());
                }
                else
                {
                    presetNumber = random.nextInt(commentPresets.size() - 3);
                    //This makes sure normal users dont access the troll comments
                }

                mentionedUser = null;

                if (presetNumber >= 4 && presetNumber < 4 + (users.size() * 3))
                {
                    mentionedUser = users.get((presetNumber - 4) / 3);
                }

            }
            while (author == postAuthor || author == mentionedUser);

            String content = commentPresets.get(presetNumber);
            comments.add(new Comment(author, mentionedUser, content));
            // Makes sure the comments are printed
        }
        return comments;
    }
}
