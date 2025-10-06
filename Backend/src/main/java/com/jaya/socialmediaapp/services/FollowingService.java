package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Following;

import java.util.List;

public interface FollowingService {
     String addFollowing(Following following);
     List<Following> getFollowing(String userName);
}
