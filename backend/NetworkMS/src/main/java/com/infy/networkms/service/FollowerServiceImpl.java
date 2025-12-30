package com.infy.networkms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.networkms.entity.Follower;
import com.infy.networkms.repository.FollowerRepository;

@Service
public class FollowerServiceImpl implements FollowerService {
	
	@Autowired
	private FollowerRepository repository;
	
	@Override
	public void follow(Long followerId, Long followedId) {
		Follower follower = new Follower();
		follower.setFollowedId(followedId);
		follower.setFollowerId(followerId);
		repository.save(follower);
	}
	
	@Override
	public void unfollow(Long followerId, Long followedId) {
		repository.findAll()
				  .stream()
				  .filter(f -> f.getFollowerId().equals(followerId) && f.getFollowedId().equals(followedId))
				  .findFirst()
				  .ifPresent(repository::delete);
	}

	@Override
	public List<Follower> following(Long userId) {
		return repository.findByFollowerId(userId);
	}
}
