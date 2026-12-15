public class Comment
{
    private User author;
    private User mentionedUser;
    private String content;

    public Comment(User author, User mentionedUser, String content)
    {
        this.author = author;
        this.mentionedUser = mentionedUser;
        this.content = content;
    }

    //getters
    public User getAuthor()
    {
        return author;
    }

    public User getMentionedUser()
    {
        return mentionedUser;
    }

    public String getContent()
    {
        return content;
    }
}