public class TrollAccount extends User
{
    public TrollAccount(String fname, String lname, int age, String country, String hobby, String food, String show, String character)
    {
        super(fname, lname, age, country, hobby, food, show, character);
    }

    @Override
    public void displayAccountType()
    {
        System.out.println("Account type: Troll Account");
    }
}
