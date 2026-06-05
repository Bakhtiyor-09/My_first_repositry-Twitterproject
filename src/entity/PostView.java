package entity;

public class PostView {
    private int postId;
    private int userId;

    public PostView(int postId, int userId) {
        this.postId = postId;
        this.userId = userId;
    }

    public int getPostId() {
        return postId;
    }

    public int getUserId() {
        return userId;
    }
}
