import java.util.ArrayList;

public class CommentFrame 
{
    public CommentFrame(ArrayList<Comment> comments)
    {
        //preset for how the comments are layed out under the posts
        for(Comment comment : comments)
        {
            System.out.println("----------------------");
            System.out.println(comment.getAuthor().getFname());
            System.out.println(comment.getContent());
        }
    }    
}
