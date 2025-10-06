package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Post;

import java.util.List;

public interface PostService {
     String createPost(Post post);
     List<Post> showPost(String userName);
     List<Post> getFollowingUserPost(String userName);
     boolean checkPostId(int postId,String givenUserName);
}
