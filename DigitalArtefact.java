import java.util.Scanner;

public class DigitalArtefact 
{
    public static void main(String[] args)
    {
        Scanner myscanner = new Scanner(System.in);
        System.out.println("Hello and welcome to the programme. Before we start, lets collect some data about you.");
        
        System.out.println("What is your first name?");
        String fname = myscanner.nextLine();

        System.out.println("What is your surname?");
        String surname = myscanner.nextLine();

        System.out.println("How old are you?");
        String age = myscanner.nextLine();

        System.out.println("What country are you from?");
        String country = myscanner.nextLine();

        System.out.println("What is one of your favourite hobbies?");
        String hobby = myscanner.nextLine();

        System.out.println("What is your favourite food?");
        String food = myscanner.nextLine();

        System.out.println("Ok, all the information has been gathered.");

        System.out.println("Welcome to the Imagisphere " + fname + " " + surname + ".");

        System.out.println("Menu:");
        System.out.println("Option 1: See your Account information");
        System.out.println("Option 2: Look at new posts");
        System.out.println("Option 3: See your own posts");
        System.out.println("Option 4: Log Out");
        
        String choice = "yes";

        while(choice.equals("yes"))
        {
            System.out.println("Please select (1-4)");
            int option = myscanner.nextInt();
            myscanner.nextLine();

            while(option < 1 || option > 4)
            {
                System.out.println(option + " is not a valid choice.");
                break;
            }


            if(option == 1)
            {
                option1(choice, fname, myscanner);
            }

            else if(option == 2)
            {
                option2(choice, fname, myscanner);
            }

            else if(option == 3)
            {
                option3(choice, fname, myscanner);
            }

            else if(option == 4)
            {
                option4(choice, fname, myscanner);
            }
        }

        while(!choice.equals("no"))
        {
            System.out.println("Do you wish to proceed? (Yes/No)");
            choice = myscanner.nextLine();
        }

        System.out.println("The programme will exit now. Goodbye!");


    }

    public static void option1(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the first option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        choice = myscanner.nextLine();
    }
    
    public static void option2(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the second option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        choice = myscanner.nextLine();
    }

    public static void option3(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the third option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        choice = myscanner.nextLine();
    }

    public static void option4(String choice, String fname, Scanner myscanner)
    {
        System.out.println("Great job " + fname + " you have selected the fourth option");
        System.out.println("Do you wish to proceed? (Yes/No)");
        choice = myscanner.nextLine();
    }

    public static void fyp()
    {
        
    }

}
