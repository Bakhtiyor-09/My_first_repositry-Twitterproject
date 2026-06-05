package repository;

import dto.PostDTO;
import dto.UserDTO;
import entity.*;
import enums.UserRole;
import enums.UserStatus;
import static utils.Util.*;

import java.util.*;

public class Repository {
     ArrayList<User> userList=new ArrayList<>();
     List<Post> postList=new LinkedList<>();
     List<PostView> viewList=new LinkedList<>();
     List<Like> likelist=new LinkedList<>();
     List<Comment> commentlist=new LinkedList<>();



    public void registration(UserDTO dto) {
        User user=new User(userId++, dto.name(), dto.password(), UserRole.USER, UserStatus.ACTIVE);
        userList.add(user);

    }

    public Optional<User> getUserByName(String name) {
        for (User user :userList){
            if (Objects.nonNull(user) && user.getName().equals(name)){
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public void addPost(PostDTO dto) {
        Post post=new Post(postId++, dto.title(), dto.content(), currentUserId);
        postList.add(post);
    }

    public Optional<List<Post>> getPostByUserId(int currentUserId) {
        List<Post> posts=new LinkedList<>();

        for (Post post:postList){

            if (post.getUserId() ==currentUserId){

                posts.add(post);
                return Optional.of(posts);
            }
        }
        return Optional.empty();
    }

    public Optional<List<Post>> getAllPost() {

        return Optional.of(postList);
    }

    public boolean deletePost(int expostid) {
        for (Post post:postList){
            if (post.getId() ==expostid){
                 postList.remove(post);
                return true;
            }
        }
        return false;
    }

    public Optional<Post> getPostById(int postid) {
        for (Post post : postList) {
            if (post.getId() == postid){
                PostView view=new PostView(post.getId(),post.getUserId());
                viewList.add(view);
                return Optional.of(post);
            }
        }
        return Optional.empty();
    }

    public int viewCount(int id) {
        int count=0;
        for (PostView view1:viewList){
            if (view1.getPostId() == id){
                count++;
            }
        }

        return  count;
    }

    public boolean MakeLike(int postid, int userid) {
        Like like=new Like(postid,userid);
        likelist.add(like);
        return true;
    }
    public int likeCount(int postid){

        int count=0;

        for(Like like:likelist){
            if (like.getPostId() == postid){
                count++;
            }
        }
        return count;
    }

    public Optional<List<Comment>> getpostComments(int id) {

        List<Comment> comments=new LinkedList<>();

        for (Comment comment:commentlist){
            if (comment.getPostId() == id ){
                comments.add(comment);
            }
        }
        return Optional.of(comments);
    }
    public void addComment(int postId,String title){
        Comment comment=new Comment(postId,title);
        commentlist.add(comment);
    }
}
