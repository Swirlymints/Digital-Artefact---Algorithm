import java.util.*;

public class Main 
{
    public static void main(String[] args)
    {
        // This section uses scanners to collect data entered by users

        Scanner myscanner = new Scanner(System.in);
        System.out.println("Hello and welcome to the programme. Before we start, lets collect some data about you.");
        
        System.out.println("What is your first name?");
        String fname = myscanner.nextLine();

        System.out.println("What is your surname?");
        String lname = myscanner.nextLine();

        System.out.println("How old are you?");
        int age = myscanner.nextInt();
        myscanner.nextLine();

        System.out.println("What country are you from?");
        String country = myscanner.nextLine();

        System.out.println("What is one of your favourite hobbies?");
        String hobby = myscanner.nextLine();

        System.out.println("What is your favourite food?");
        String food = myscanner.nextLine();

        System.out.println("What is your favourite show?");
        String faveshow = myscanner.nextLine();

        System.out.println("What is your favourite Character from " + faveshow + "?");
        String favechar = myscanner.nextLine();

        User myUser = new User (fname, lname, age, country, hobby, food, faveshow, favechar);
        // A user object is created with the information provided

        ArrayList<User> users = PresetData.createUsers();
        // This creates an array with other users already added
        users.add(myUser);

        ArrayList<String> postPresets = PresetData.createPosts(users, myUser);
        // Creates posts using the users information

        ArrayList<Post> posts = PresetData.generatePosts(users, postPresets);
        // This is where a random user is assigned one of the created posts

        ArrayList<String> commentPresets = PresetData.createComments(users, myUser);
        // Creates comments using the users information

        for (Post post : posts)
        {
            ArrayList<Comment> postComments = PresetData.generateComments(users, commentPresets, post.getAuthor());

            for (Comment comment : postComments)
            {
                post.addComment(comment);
            }
        }


        System.out.println("Ok, all the information has been gathered.");

        System.out.println("Welcome to the Imagisphere " + fname + " " + lname + ".");
    
        String choice = "yes";
        // choice is preset to yes so the code runs and being no will cause the program to finish
        

        while(choice.equals("yes"))
        {
            System.out.println("\nMenu:");
            System.out.println("Option 1: See your Account information");
            System.out.println("Option 2: Look at new posts");
            System.out.println("Option 3: See posts by users");
            System.out.println("Option 4: Log Out");
            //Presents the options that can be picked from the menu
            
            System.out.println("Please select (1-4)");
            int option = myscanner.nextInt();
            myscanner.nextLine();

            // If an option entered is not valid, program will loop until it is
            while(option < 1 || option > 4)
            {
                System.out.println(option + " is not a valid choice.");
                break;
            }
            
            if(option == 1)
            {
                option1(choice, fname, lname, age, country, myscanner);
            }

            else if(option == 2)
            {
                option2(myscanner, posts);
            }

            else if(option == 3)
            {
                option3(myscanner, users, posts);
            }

            //Option 4 lets the user log out/exit the program
            else if(option == 4)
            {
                System.out.println("Do you wish to log out? (Yes/No)");
                choice = myscanner.nextLine();

                //Validates that the inputted choice is correct and if not will keep prompting the user
                while(!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no"))
                {
                    System.out.println("Please enter Yes or No.");
                    choice = myscanner.nextLine();
                }

                if(choice.equalsIgnoreCase("yes"))
                {
                    choice = "no";
                }

                else
                {
                    choice = "yes";
                }
            }
        }
        
        System.out.println("The programme will exit now. Goodbye!");
    }

    // Prints basic user information
    public static void option1(String choice, String fname, String lname, int age, String country, Scanner myscanner)
    {
        System.out.println("Fetching account details...");
        System.out.println("Name: " + fname + " " + lname);
        System.out.println("Age: " + age);
        System.out.println("Country: " + country);
    }
    
    // Lets you see posts from the other users
    public static void option2(Scanner myscanner, ArrayList<Post>posts)
    {
        int postNumber = 0;
        String choice = "";

        while (postNumber < posts.size())
        {
            Post post = posts.get(postNumber);

            //Prints the post
            System.out.println("\n----------------------");
            System.out.println(post.getAuthor().getFname());
            System.out.println(post.getContent());
            System.out.println("\n----------------------");
            System.out.println("Comments");

            //Prints the comments that will go under the post
            new CommentFrame(post.getComments());

            //gives the user a choice to see more posts or go back to the menu
            System.out.println("\n----------------------");
            System.out.println("1. Next post");
            System.out.println("2. Return to menu");

            choice = myscanner.nextLine();

            if (choice.equals("1"))
            {
                postNumber++;
            }

            else if (choice.equals("2"))
            {
                break;
            }

            else
            {
                System.out.println("Invalid choice. Please select 1 or 2.");
            }

        }

        //if posts run out then the user is told and sent back to the menu
        if (postNumber >= posts.size())
        {
            System.out.println("You have reached the end of the posts.");
        }
    }

    public static void option3(Scanner myscanner, ArrayList<User> users, ArrayList<Post> posts)
    {
        String choice = "";

        while (!choice.equals("x"))
        {
            System.out.println("\n----------------------");
            System.out.println("USERS");
            System.out.println("----------------------");

            // Display all users
            for (int i = 0; i < users.size(); i++)
            {
                System.out.println((i + 1) + ". " + users.get(i).getFname() + " " + users.get(i).getLname());;
            }

            System.out.println("\nPress x to return to menu");
            System.out.println("Please select a user:");

            choice = myscanner.nextLine();

            if (choice.equals("x"))
            {
                break;
            }

            int userNumber;

            try
            {
                userNumber = Integer.parseInt(choice);
            }
            catch (NumberFormatException e)
            {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (userNumber < 1 || userNumber > users.size())
            {
                System.out.println("That user does not exist.");
                continue;
            }

            // Retrieve the selected user
            User selectedUser = users.get(userNumber - 1);

            System.out.println("\n----------------------");
            System.out.println(selectedUser.getFname() + " " + selectedUser.getLname());
            selectedUser.displayAccountType();
            System.out.println("----------------------");

            // Display all posts belonging to that user
            for (Post post : posts)
            {
                if (post.getAuthor() == selectedUser)
                {
                    System.out.println("\n" + post.getContent());
                    System.out.println("----------------------");
                }
            }

            System.out.println("\nPress enter to view another user");
            System.out.println("Enter x to return to menu");

            choice = myscanner.nextLine();
        }
    }
}
