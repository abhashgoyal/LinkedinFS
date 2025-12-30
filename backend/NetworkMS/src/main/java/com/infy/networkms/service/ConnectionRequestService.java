package com.infy.networkms.service;

import java.util.List;

import com.infy.networkms.entity.ConnectionRequest;
import com.infy.networkms.exception.LinkedInException;

public interface ConnectionRequestService {
	void sendRequest(Long requesterId, Long receiverId);
	void acceptRequest(Long requestId) throws LinkedInException;
	void rejectRequest(Long requestId) throws LinkedInException;
	List<ConnectionRequest> pendingRequests(Long userId);
}
