package com.infy.networkms.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.infy.networkms.entity.Connection;

@Repository
public interface ConnectionRepository extends JpaRepository<Connection, Long> {

    Page<Connection> findByUserId(Long userId, Pageable pageable);
    List<Connection> findByUserId(Long userId);

    @Query("SELECT c.connectedUserId FROM Connection c WHERE c.userId = :userId")
    List<Long> findConnectedUserIds(@Param("userId") Long userId);

    @Query("""
      SELECT c FROM Connection c
      WHERE c.userId = :userId AND c.connectedUserId IN :ids
    """)
    List<Connection> findMutualConnections(@Param("userId") Long userId, @Param("ids") List<Long> ids);

    @Query("""
      SELECT c FROM Connection c
      WHERE c.userId <> :userId
      AND c.industry = :industry
      AND c.location = :location
    """)
    Page<Connection> findPeopleYouMayKnow(
    		@Param("userId") Long userId, 
    		@Param("industry") String industry,
    		@Param("location") String location, 
    		Pageable pageable
    	);
}