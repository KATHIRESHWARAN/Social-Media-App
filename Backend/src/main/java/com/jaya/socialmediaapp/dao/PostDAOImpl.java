/**
 *      Post DAO
 *
 *  1. insertPost() - insert post into the databases
 *  2. getPost() - get All posts for given user from the databases
 *  3. checkPostId() - get Post I'd from the database
 *  4. getUserId() - get user id in the post table from the database
 *
 */


package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Post;
import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PostDAOImpl implements PostDAO {

    private final Connection con = CreatedConnection.getConnection();

    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public int insertPost(int userId, Post post) throws SQLException {
        String query = "INSERT INTO post (user_id,content,created_at) VALUES (?,?,?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,userId);
        preparedStatement.setString(2,post.getContent());
        Timestamp postCreatedAt = Timestamp.valueOf(post.getPostCreatedAt());
        preparedStatement.setTimestamp(3, postCreatedAt);
        return preparedStatement.executeUpdate();
    }

    @Override
    public List<Post> getPost(String userName) throws SQLException {
        int userId = userDAO.getUserId(userName);
        String query = "SELECT p.post_id, p.user_id, p.content, p.created_at, p.comment_count, p.like_count FROM post p INNER JOIN users u ON p.user_id = u.user_id WHERE p.user_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,userId);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<Post> postsList = new ArrayList<>();
        while (resultSet.next()) {
            int postId = resultSet.getInt("post_id");
            String content = resultSet.getString("content");
            Timestamp createdAtTimestamp = resultSet.getTimestamp("created_at");
            LocalDateTime PostCreatedAt = createdAtTimestamp.toLocalDateTime();
            int commentCount = resultSet.getInt("comment_count");
            int likesCount = resultSet.getInt("like_count");
            // Create a Post object and add it to the list
            postsList.add(new Post(postId, userName, content, PostCreatedAt, commentCount, likesCount));
        }

        return postsList;
    }

    public List<Post> getFollowingUserPost(String userName) throws SQLException{
    	int userId = userDAO.getUserId(userName);
        String query = "SELECT f.following_id, p.post_id, p.content, p.created_at, p.comment_count, p.like_count FROM post p INNER JOIN following f ON p.user_id=f.following_id INNER JOIN users u ON f.user_id=u.user_id WHERE u.user_id=? AND p.created_at >= NOW() - INTERVAL '1 day'";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,userId);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<Post> postsList = new ArrayList<>();
        while (resultSet.next()) {
        	int followingId = resultSet.getInt("following_id");
        	String followingName = userDAO.getUserName(followingId);
            int postId = resultSet.getInt("post_id");
            String content = resultSet.getString("content");
            Timestamp createdAtTimestamp = resultSet.getTimestamp("created_at");
            LocalDateTime PostCreatedAt = createdAtTimestamp.toLocalDateTime();
            int commentCount = resultSet.getInt("comment_count");
            int likesCount = resultSet.getInt("like_count");
            postsList.add(new Post(postId, followingName, content, PostCreatedAt, commentCount, likesCount));
        }

        return postsList;
    }

    @Override
    public int checkPostId(int postId) throws SQLException {
        String query = "SELECT COUNT(*) FROM post WHERE post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();
        int result = 0;
        while (resultSet.next()){
            result = resultSet.getInt(1);
        }
        return result;
    }

    @Override
    public int getUserId(int postId) throws SQLException {
        String query = "SELECT user_id FROM post WHERE post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();
        int result = 0;
        while (resultSet.next()){
            result = resultSet.getInt("user_id");
        }
        return result;
    }


}
