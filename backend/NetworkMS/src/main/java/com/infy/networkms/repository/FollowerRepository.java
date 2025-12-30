package com.infy.networkms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.networkms.entity.Follower;

@Repository
public interface FollowerRepository  extends JpaRepository<Follower, Long> {

    List<Follower> findByFollowerId(Long followerId);
}
