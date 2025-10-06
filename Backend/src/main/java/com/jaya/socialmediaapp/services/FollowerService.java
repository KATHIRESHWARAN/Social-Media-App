package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Followers;

import java.util.List;

public interface FollowerService {
     List<Followers> getFollowers(String userName);

}
