/**
 *      Comment Service
 *
 *      1. createComment() - To create a comments for  post
 *      2.showComments() - To Show the All Comments for each Posts
 *
 */

package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Comment;
import com.jaya.socialmediaapp.dao.CommentDAOImpl;
import com.jaya.socialmediaapp.dao.PostDAOImpl;
import com.jaya.socialmediaapp.dao.UserDAOImpl;

import java.sql.SQLException;
import java.util.List;


public class CommentServiceImpl implements CommentService{
    CommentDAOImpl commentDAO = new CommentDAOImpl();
    UserDAOImpl userDAO = new UserDAOImpl();
    PostDAOImpl postDAO = new PostDAOImpl();

    @Override
    public String createComment(Comment comment){
        try{
            int commenterId = userDAO.getUserId(comment.getCommenterName());

            if(postDAO.checkPostId(comment.getPostId()) == 0){ // check whether given post id is available in the Post Table
                return "Invalid Post ID.";
            }
            if(commentDAO.insertComments(commenterId,comment) != 0){
                return "Comment Added Successfully";
            }
        }
        catch (SQLException e){
            return e.getMessage();
        }
        return "No Comments Added";
    }

    @Override
    public List<Comment> showComments(int postId){
        List<Comment> commentList;
        try{

            commentList = commentDAO.getComments(postId);

        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return commentList;
    }


}
