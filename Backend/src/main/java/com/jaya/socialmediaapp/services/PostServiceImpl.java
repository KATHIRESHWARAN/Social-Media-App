package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Post;
import com.jaya.socialmediaapp.dao.PostDAOImpl;
import com.jaya.socialmediaapp.dao.UserDAOImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PostServiceImpl implements PostService{
    PostDAOImpl postDAO = new PostDAOImpl();
    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public String createPost(Post post){
        try{
            int userId = userDAO.getUserId(post.getUserName());

            if(postDAO.insertPost(userId,post) != 0){
                return "Post Added Successfully";
            }
        } catch (SQLException e) {
            return e.getMessage();
        }

        return "Post not Added.";
    }

    @Override
    public List<Post> showPost(String userName){
        List<Post> postList = new ArrayList<>();
        try{
             postList = postDAO.getPost(userName);
        }
        catch (SQLException e) {
            e.getMessage();
        }
        return postList;
    }
    
    @Override
    public List<Post> getFollowingUserPost(String userName){
        List<Post> followingUserPostList = new ArrayList<>();
        try{
        	followingUserPostList = postDAO.getFollowingUserPost(userName);
        }
        catch (SQLException e) {
            e.getMessage();
        }
        return followingUserPostList;
    }

    @Override
    public boolean checkPostId(int postId,String givenUserName){
        try{
            if(postDAO.checkPostId(postId) != 0) {
                int userId = postDAO.getUserId(postId);
                String userName = userDAO.getUserName(userId);
                if (userName != null && userName.equals(givenUserName)) {
                    return true;
                }
            }
        } catch (SQLException e) {
            e.getMessage();
        }
        return false;
    }

}
