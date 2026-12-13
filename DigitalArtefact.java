import java.util.*;

public class DigitalArtefact 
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

        User Myuser = new User (fname, lname, age, country, hobby, food, faveshow, favechar);
        // A user object is created with the information provided

        ArrayList<User> users = PresetData.createUsers();
        // This creates an array with other users already added

        ArrayList<String> postPresets = PresetData.createPosts(users, Myuser);
        // Creates posts using the users information

        ArrayList<Post> posts = PresetData.generatePosts(users, postPresets);
        // This is where a random user is assigned one of the created posts

        System.out.println("Ok, all the information has been gathered.");

        System.out.println("Welcome to the Imagisphere " + fname + " " + lname + ".");

        System.out.println("Menu:");
        System.out.println("Option 1: See your Account information");
        System.out.println("Option 2: Look at new posts");
        System.out.println("Option 3: See your own posts");
        System.out.println("Option 4: Log Out");
        //Presents the options that can be picked from the menu
        
        String choice = "yes";
        // choice is preset to yes so the code runs and being no will cause the program to finish
        

        while(choice.equals("yes"))
        {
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
                option2(choice, fname, myscanner, posts);
            }

            else if(option == 3)
            {
                option3(choice, fname, myscanner);
            }

            else if(option == 4)
            {
                System.out.println("Do you wish to log out? (Yes/No)");
                choice = myscanner.nextLine();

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
    public static String option1(String choice, String fname, String lname, int age, String country, Scanner myscanner)
    {
        System.out.println("Fetching account details...");
        String strage = String.valueOf(age);
        account(fname,lname,strage,country);
        System.out.println("Would you like to go back to the menu or quit? (Yes/Quit)");
        return choice = myscanner.nextLine();
    }
    
    // Lets you see posts from the other users
    public static String option2(String choice, String fname, Scanner myscanner, ArrayList<Post>posts)
    {
        System.out.println("Great job " + fname + " you have selected the second option");
        new PostFrame(posts);
        
        System.out.println("Do you wish to proceed? (Yes/No)");
        return choice = myscanner.nextLine();
    }

    public static String option3(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the third option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        return choice = myscanner.nextLine();
    }

    public static String option4(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the fourth option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        return choice = myscanner.nextLine();
    }

    public static void account(String fname, String lname, String age, String country)
    {
        System.out.println("Name: " + fname + " " + lname);
        System.out.println("Age: " + age);
        System.out.println("Country: " + country); 
    }

}
