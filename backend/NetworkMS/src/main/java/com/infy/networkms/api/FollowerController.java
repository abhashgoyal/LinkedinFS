package com.infy.networkms.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.networkms.dto.ApiResponse;
import com.infy.networkms.entity.Follower;
import com.infy.networkms.service.FollowerServiceImpl;

@RestController
@RequestMapping("/api/v1/follow")
public class FollowerController {
	@Autowired
	private FollowerServiceImpl service;

    @PostMapping
    public ApiResponse<String> follow(@RequestParam Long followerId, @RequestParam Long followedId) {
    	service.follow(followerId, followedId);
        return ApiResponse.success(null, "Followed");
    }

    @DeleteMapping
    public ApiResponse<String> unfollow(@RequestParam Long followerId, @RequestParam Long followedId) {
        service.unfollow(followerId, followedId);
        return ApiResponse.success(null, "Unfollowed");
    }
    @GetMapping
    public ApiResponse<List<Follower>> following(@RequestParam Long userId) {
        return ApiResponse.success(service.following(userId), "Following list");
    }
}
