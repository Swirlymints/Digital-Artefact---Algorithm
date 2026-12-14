
import java.util.ArrayList;

public class Post
{
    private User author;
    private User mentionedUser;
    private String content;
    private ArrayList<Comment> comments;

    public Post(User author, User mentionedUser, String content)
    {
        this.author = author;
        this.mentionedUser = mentionedUser;
        this.content = content;
        this.comments = new ArrayList<>();
    }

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

    public ArrayList<Comment> getComments()
    {
        return comments;
    }
    
    public void addComment(Comment comment)
    {
        comments.add(comment);
    }
}