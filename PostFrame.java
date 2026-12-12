import java.util.ArrayList;

public class PostFrame 
{
    public PostFrame(ArrayList<Post> posts)
    {
        for(Post post : posts)
        {
            System.out.println();
            System.out.println(post.getAuthor().getFname());
            System.out.println();
            System.out.println(post.getContent());
            System.out.println();
        }
    }    
}
