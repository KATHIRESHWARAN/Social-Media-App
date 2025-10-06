package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Like;

import java.util.List;

public interface LikeService {
     String createLike(Like like);
     List<Like> showLikes(int postId);
}
