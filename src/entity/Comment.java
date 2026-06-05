package entity;

public class Comment {
    private int postId;
    private String title;

    public Comment(int postId,String title) {
       this.postId=postId;
        setTitle(title);

    }

    public int getPostId() {
        return postId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
       if (title != null && title.length() >0)this.title = title;
    }



}
