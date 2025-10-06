package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Like;
import com.jaya.socialmediaapp.dao.LikeDAOImpl;
import com.jaya.socialmediaapp.dao.PostDAOImpl;

import java.sql.SQLException;
import java.util.List;

public class LikeServiceImpl implements LikeService{
    LikeDAOImpl likeDAO = new LikeDAOImpl();
    PostDAOImpl postDAO = new PostDAOImpl();

    @Override
    public String createLike(Like like) {
        try {
            String likedUserName = likeDAO.getUserName(like.getPostId());
        	if(likedUserName != null && likedUserName.equals(like.getUserName())){
        		return "Likes Already Exixts";
        	}
            
            if(likeDAO.insertLikes(like) != 0){
                return "Likes Added Successfully.";
            }
        }
        catch (SQLException e) {
            return e.getMessage();
        }

        return null;
    }

    @Override
    public List<Like> showLikes(int postId){
        List<Like> likeList;
        try{
            likeList = likeDAO.getLikes(postId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return likeList;
    }
}
