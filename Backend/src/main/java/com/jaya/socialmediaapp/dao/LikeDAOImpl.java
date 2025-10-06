/**
 *      Likes DAO
 *
 *     1.insertLikes() - insert likes details into the database
 *     2.getLikes() - get All likes for each post from the database
 *     3.updateLikeCount() - update Likes Count for each post
 *     4.getLikeCount() - get Likes count for each post
 *
 */

package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Like;
import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LikeDAOImpl implements LikeDAO{
    private final Connection con = CreatedConnection.getConnection();

    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public int insertLikes(Like like) throws SQLException {
        int userId = userDAO.getUserId(like.getUserName());
        String query = "INSERT INTO likes (post_id,user_id) VALUES (?,?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,like.getPostId());
        preparedStatement.setInt(2,userId);
        int result = preparedStatement.executeUpdate();
        updateLikeCount(like.getPostId());
        return result;
    }

    @Override
    public List<Like> getLikes(int postId) throws SQLException {
        String query = "SELECT l.user_id FROM likes l INNER JOIN post p ON l.post_id = p.post_id WHERE l.post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();

        List<Like> likeList = new ArrayList<>();

        while (resultSet.next()){
            int userId = resultSet.getInt("user_id");
            String userName = userDAO.getUserName(userId);
            // Create an anonymous object and add it to the list
            likeList.add(new Like(postId,userName));
        }

        return likeList;
    }

    @Override
    public String getUserName(int postId)throws SQLException{
    	String query = "SELECT user_id FROM likes WHERE post_id = ?";
    	PreparedStatement preparedStatement = con.prepareStatement(query);
    	preparedStatement.setInt(1, postId);
    	ResultSet resultSet = preparedStatement.executeQuery();
    	String result = null;
        while (resultSet.next()){
            int userId = resultSet.getInt("user_id");
            result = userDAO.getUserName(userId);
        }
        return result;
    }
    
    @Override
    public int getLikeCount(int postId) throws SQLException {
        String query = "SELECT like_count FROM post WHERE post_id = ?";
        PreparedStatement preparedStatement= con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();

        int count = 0;
        while (resultSet.next()){
            count = resultSet.getInt("like_count");
        }
        return count;
    }

    @Override
    public void updateLikeCount(int postId) throws SQLException {
        String query = "UPDATE post SET like_count = ? WHERE post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        int count = getLikeCount(postId);
        count += 1;
        preparedStatement.setInt(1, count);
        preparedStatement.setInt(2, postId);
        preparedStatement.executeUpdate();
    }

	
}
