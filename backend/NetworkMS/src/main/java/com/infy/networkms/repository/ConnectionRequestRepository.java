package com.infy.networkms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infy.networkms.entity.ConnectionRequest;
import com.infy.networkms.entity.RequestStatus;

@Repository
public interface ConnectionRequestRepository  extends JpaRepository<ConnectionRequest, Long> {

    List<ConnectionRequest> findByReceiverIdAndStatus(Long receiverId, RequestStatus status);
}
