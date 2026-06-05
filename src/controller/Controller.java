package controller;

import dto.PostDTO;
import dto.UserDTO;
import entity.Comment;
import entity.Post;
import enums.UserRole;
import servise.Servise;

import javax.swing.text.View;
import java.util.List;
import java.util.Objects;

import static utils.Util.*;
public class Controller {
    Servise servise=new Servise();




   public void start(){
        while (true){
            System.out.println("""
                    1.Log in
                    2.Registration
                    0.Exit
                    """);
            int menu=getNum("Choose");
            switch (menu){
                case 1->logIn();
                case 2->registration();
                case 0->{return;}
            }
        }
   }


   public void logIn(){
       String name= getStr("Enter your name");
       String pass= getStr("Enter your password");
       UserDTO dto=new UserDTO(name,pass);
       boolean res=servise.logIn(dto);
       if (!res){
           System.out.println("Name or password is wrong");
           return;
       }
       currentUserId=userId;

        if (servise.getStatus(name).getRole().equals(UserRole.USER)){
           System.out.println("Successful");
           userMenu();
       }
       else if (servise.getStatus(name).getRole().equals(UserRole.ADMIN)){
           System.out.println("Successful");
           adminMenu();
       }
   }


   public void registration(){
        String name= getStr("Enter your name");
        String pass= getStr("Enter your password");
       UserDTO dto=new UserDTO(name,pass);
       boolean res = servise.registration(dto);
       if (res){
           System.out.println("Successful");
       } else {
           System.out.println("Error");
       }

   }



   public void userMenu(){
       System.out.println("""
               1.Add post
               2.Show my posts
               3.Show global posts
               4.delete post
               0.Exit
               """);
       int menu=getNum("Choose");
       switch (menu){
           case 1 ->addPost();
           case 2 ->showMyPosts();
           case 3 ->showGlobalPosts();
           case 4 ->deletePost();
           case 0 ->{return;}
       }
   }


   public void addPost(){
       String title=getStr("Enter title");
       String content=getStr("Enter content");
       PostDTO dto=new PostDTO(title,content);
       boolean b = servise.addPost(dto);
       if (b){
           System.out.println("Successful");
       } else {
           System.out.println("Error");

       }
   }


   public void showMyPosts(){
      List<Post> b= servise.showMyPosts(currentUserId);
      if (Objects.isNull(b)){
          System.out.println("Posts wore not found");
         return;
      }
      for (int i = 0; i < b.size(); i++) {
           System.out.println(b);
       }
   }


   public void showGlobalPosts(){
      List<Post> posts= servise.getAllPost();
       if (Objects.isNull(posts)){
           System.out.println("Posts wore not found");
           return;
       }
       for (int i = 0; i < posts.size(); i++) {
           System.out.println(posts);
       }
       int postid=getNum("Choose by id");
       Post post=servise.getPostById(postid);
       if (Objects.isNull(post)){
           System.out.println("Error");
       }
       System.out.println(" Title" + post.getTitle());
       System.out.println(" Content" +post.getContent());
       System.out.println("Views : "+servise.viewCount(post.getId()) + "Likes : "+servise.likecount(post.getId()) + "Comments");
       System.out.println("""
               1.Like
               2.See comments
               """);
        int menu=getNum("Choose ");
        switch (menu){
            case 1 ->MakeLike(post.getId(),post.getUserId());
            case 2 ->seeComments(post.getId());
            case 3 ->{}
        }
   }

    private void seeComments(int id) {
       List<Comment> comments =servise.getPostComments(id);

       if (Objects.isNull(comments)){
           System.out.println("Error");
       }

       for(Comment comment:comments){
           System.out.println("~~~~~~~~~~~~~~~");
           System.out.println(comment);
       }
        System.out.println("1.Add comment ");
       int menu=getNum("Choose");
       if (menu ==1){
           String  title=getStr("Create comment");
           int postId =getNum("Enter id");
           servise.addComment(postId,title);
       }

    }

    public void deletePost(){
        showMyPosts();
       int expostid = getNum("Choose by id");
       boolean b=servise.deletePost(expostid);
       if (b){
           System.out.println("Posts was Successfully deleted ");
       } else {
           System.out.println("Error");
       }

   }

   public void MakeLike(int postid,int userid){
     boolean b =  servise.MakeLike(postid,userid);
     if (b){
         System.out.println("Successful");
     } else{
         System.out.println("Error");
     }
   }






   public void adminMenu(){

   }

}
