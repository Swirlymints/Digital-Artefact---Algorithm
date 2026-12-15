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

    public User(String newFname, String newLname, int newAge, String newCountry, String newHobby, String newFood, String newShow, String newChar)
    {
        this.fname = newFname;
        this.lname = newLname;
        this.age = newAge;
        this.country = newCountry;
        this.hobby = newHobby;
        this.food = newFood;
        this.show = newShow;
        this.character = newChar;
    }
    //Getters and setters for all the attributes
    public String getFname()
    {
        return fname;
    }

    public void setFname(String newFname)
    {
        this.fname = newFname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String newLname)
    {
        this.lname = newLname;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int newAge)
    {
        this.age = newAge;
    }

    public String getCountry()
    {
        return country;
    }

    public void setCountry(String newCountry)
    {
        this.country = newCountry;
    }

    public String getHobby()
    {
        return hobby;
    }

    public void setHobby(String newHobby)
    {
        this.fname = newHobby;
    }

    public String getFood()
    {
        return food;
    }

    public void setFood(String newFood)
    {
        this.food = newFood;
    }

    public String getShow()
    {
        return show;
    }

    public void setShow(String newShow)
    {
        this.show = newShow;
    }

    public String getCharacter()
    {
        return character;
    }

    public void setCharacter(String newChar)
    {
        this.character = newChar;
    }
}
