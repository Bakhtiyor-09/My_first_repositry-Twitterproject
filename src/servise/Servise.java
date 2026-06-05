package servise;

import dto.PostDTO;
import dto.UserDTO;
import entity.Comment;
import entity.Post;
import entity.User;
import repository.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Servise {
    Repository repository=new Repository();

    public boolean registration(UserDTO dto) {
        if (dto.name() == null && dto.name().length() <= 1) {
          return false;
        }
        if (dto.password() ==null&&dto.password().length()<=0 ){
            return false;
        }
        repository.registration(dto);
        return true;
    }

    public boolean logIn(UserDTO dto) {
        Optional<User> user = repository.getUserByName(dto.name());
        User user1=user.get();
        if (Objects.nonNull(user1) && user1.getPassword().equals(dto.password())){
            return true;
        }
        return false;
    }

    public User getStatus(String name) {
        Optional<User> userByName = repository.getUserByName(name);
        User user=userByName.get();

        return user;
    }

    public boolean addPost(PostDTO dto) {
        if (dto.title() ==null && dto.title().length() <=1){
            return false;
        }
        if (dto.content() == null && dto.content().length() <= 1) {
            return false;
        }
        repository.addPost(dto);
        return true;
    }

    public List showMyPosts(int currentUserId) {
        if (currentUserId <10){
            return null;
        }
       Optional<List<Post>> posts= repository.getPostByUserId(currentUserId);
        List<Post>posts2=posts.get();
        return posts2;
    }

    public List<Post> getAllPost() {
       Optional<List<Post>> posts= repository.getAllPost();
       List<Post>posts1=posts.get();
       return posts1;
    }

    public boolean deletePost(int expostid) {
        if (expostid <100){
            return false;
        }
        boolean b = repository.deletePost(expostid);
        return b;
    }

    public Post getPostById(int postid) {
        if (postid < 100){
            return null;
        }
       Optional<Post> post=repository.getPostById(postid);
        Post post1=post.get();
        return post1;
    }

    public int viewCount(int id) {
        return repository.viewCount(id);

    }

    public boolean MakeLike(int postid, int userid) {
        if (postid<100){
            return false;
        }
        if (userid <10){
            return false;
        }
       boolean b= repository.MakeLike(postid,userid);
        return b;
    }

    public int likecount(int id) {
        return repository.likeCount(id);
    }

    public List<Comment> getPostComments(int id) {
        if (id < 100){
            return null;
        }

        Optional<List<Comment>> comments = repository.getpostComments(id);
        List<Comment>comments1=comments.get();
        return comments1;
    }

    public void addComment(int postId, String title) {
        if (postId<100){
            return;
        }
        if (title == null || title.length()<1){
            return;
        }
        repository.addComment(postId,title);
    }
}
