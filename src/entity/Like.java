package entity;

public class Like {
    private int postId;
    private int UserId;

    public Like(int postId, int userId) {
        this.postId = postId;
        UserId = userId;
    }

    public int getPostId() {
        return postId;
    }

    public int getUserId() {
        return UserId;
    }
}
