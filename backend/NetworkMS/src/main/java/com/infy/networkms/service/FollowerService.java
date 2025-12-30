package com.infy.networkms.service;

import java.util.List;

import com.infy.networkms.entity.Follower;

public interface FollowerService {
	void follow(Long followerId, Long followedId);
    void unfollow(Long followerId, Long followedId);
    List<Follower> following(Long userId);
}
