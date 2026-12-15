public class User 
{
    private String fname;
    private String lname;
    private int age;
    private String country;
    private String hobby;
    private String food;
    private String show;
    private String character;

    public User(String fname, String lname, int age, String country, String hobby, String food, String show, String character)
    {
        this.fname = fname;
        this.lname = lname;
        this.age = age;
        this.country = country;
        this.hobby = hobby;
        this.food = food;
        this.show = show;
        this.character = character;
    }
    //Getters and setters for all the attributes
    public String getFname()
    {
        return fname;
    }

    public void setFname(String fname)
    {
        this.fname = fname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String lname)
    {
        this.lname = lname;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public String getCountry()
    {
        return country;
    }

    public void setCountry(String country)
    {
        this.country = country;
    }

    public String getHobby()
    {
        return hobby;
    }

    public void setHobby(String hobby)
    {
        this.fname = hobby;
    }

    public String getFood()
    {
        return food;
    }

    public void setFood(String food)
    {
        this.food = food;
    }

    public String getShow()
    {
        return show;
    }

    public void setShow(String show)
    {
        this.show = show;
    }

    public String getCharacter()
    {
        return character;
    }

    public void setCharacter(String character)
    {
        this.character = character;
    }

    public void displayAccountType()
    {
        System.out.println("Account type: Normal User");
    }
}
