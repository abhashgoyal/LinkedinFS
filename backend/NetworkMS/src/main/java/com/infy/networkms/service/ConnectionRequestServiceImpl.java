package com.infy.networkms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.networkms.entity.Connection;
import com.infy.networkms.entity.ConnectionRequest;
import com.infy.networkms.entity.RequestStatus;
import com.infy.networkms.exception.LinkedInException;
import com.infy.networkms.repository.ConnectionRepository;
import com.infy.networkms.repository.ConnectionRequestRepository;

@Service
public class ConnectionRequestServiceImpl implements ConnectionRequestService {
	
	@Autowired
	private ConnectionRequestRepository requestRepo;
	@Autowired
	private ConnectionRepository connectionRepo;

	@Override
	public void sendRequest(Long requesterId, Long receiverId) {
		ConnectionRequest request = new ConnectionRequest();
		request.setRequesterId(requesterId);
		request.setReceiverId(receiverId);
		request.setStatus(RequestStatus.PENDING);
		requestRepo.save(request);
	}

	@Override
	public void acceptRequest(Long requestId) throws LinkedInException {
		
		ConnectionRequest request = requestRepo.findById(requestId).orElseThrow(() -> new LinkedInException("Request not found"));

		request.setStatus(RequestStatus.ACCEPTED);
		requestRepo.save(request);
		
		Connection connection = new Connection();
		connection.setUserId(request.getRequesterId());
		connection.setConnectedUserId(request.getReceiverId());
		connectionRepo.save(connection);
	}

	@Override
	public void rejectRequest(Long requestId) throws LinkedInException {
		
		ConnectionRequest request =  requestRepo.findById(requestId).orElseThrow(() -> new LinkedInException("Request not found"));
		request.setStatus(RequestStatus.REJECTED);
		requestRepo.save(request);
	}

	@Override
	public List<ConnectionRequest> pendingRequests(Long userId) {
		return requestRepo.findByReceiverIdAndStatus(userId, RequestStatus.PENDING);
	}
}
