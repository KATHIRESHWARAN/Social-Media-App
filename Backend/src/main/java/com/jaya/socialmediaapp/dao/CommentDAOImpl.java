/**
 *      Comments DAO
 *
 *     1.insertComments() - insert comments details into the database
 *     2.getComments() - get All comments for each post from the database
 *     3.updateCommentCount() - update comment Count for each post
 *     4.getCommentCount() - get comment count for each post
 *
 */

package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Comment;

import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CommentDAOImpl implements CommentDAO {
    private final Connection con = CreatedConnection.getConnection();

    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public int insertComments(int commenterId, Comment comment) throws SQLException {
        String query = "INSERT INTO comments (commenter_id,post_id,comment,created_at) VALUES (?,?,?,?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1, commenterId);
        preparedStatement.setInt(2,comment.getPostId());
        preparedStatement.setString(3,comment.getComment());
        Timestamp commentsCreatedAt = Timestamp.valueOf(comment.getCommentCreatedAt());
        preparedStatement.setTimestamp(4,commentsCreatedAt);
        int result = preparedStatement.executeUpdate();
        updateCommentCount(comment.getPostId());
        return result;
    }

    @Override
    public List<Comment> getComments(int postId) throws SQLException {
        String query = "SELECT c.commenter_id, c.comment, c.created_at FROM comments c INNER JOIN post p ON c.post_id = p.post_id WHERE c.post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();

        List<Comment> commentsList = new ArrayList<>();
        while (resultSet.next()) {
            int commenterId = resultSet.getInt("commenter_id");
            String commenterName = userDAO.getUserName(commenterId);
            String comment = resultSet.getString("comment");
            Timestamp createdAtTimestamp = resultSet.getTimestamp("created_at");
            LocalDateTime commentCreatedAt = createdAtTimestamp.toLocalDateTime();
            // Create a anonymous object and add it to the list
            commentsList.add(new Comment(postId, commenterName, comment, commentCreatedAt));
        }

        // Return the list of comments
        return commentsList;
    }

    @Override
    public void updateCommentCount(int postId) throws SQLException {
        String query = "UPDATE post SET comment_count = ? WHERE post_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        int count = getCommentCount(postId);
        count += 1;
        preparedStatement.setInt(1,count);
        preparedStatement.setInt(2,postId);
        preparedStatement.executeUpdate();
    }

    @Override
    public int getCommentCount(int postId) throws SQLException {
        String query = "SELECT comment_count FROM post WHERE post_id = ?";
        PreparedStatement preparedStatement= con.prepareStatement(query);
        preparedStatement.setInt(1,postId);
        ResultSet resultSet = preparedStatement.executeQuery();

        int count = 0;
        while (resultSet.next()){
            count = resultSet.getInt("comment_count");
        }
        return count;
    }

}
