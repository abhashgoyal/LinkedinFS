package com.infy.networkms.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.networkms.dto.ApiResponse;
import com.infy.networkms.entity.ConnectionRequest;
import com.infy.networkms.exception.LinkedInException;
import com.infy.networkms.service.ConnectionRequestServiceImpl;

@RestController
@RequestMapping("/api/v1/connections/requests")
public class ConnectionRequestController {
	@Autowired
	private ConnectionRequestServiceImpl service;
	
	@PostMapping("/send")
	public ApiResponse<String> send(@RequestParam Long requesterId, @RequestParam Long receiverId) {	
		service.sendRequest(requesterId, receiverId);
		return ApiResponse.success(null, "Request sent");
	}
	
	@PostMapping("/accept")
	public ApiResponse<String> accept(@RequestParam Long requestId) throws LinkedInException {
		service.acceptRequest(requestId);
		return ApiResponse.success(null, "Request accepted");
	}

	@PostMapping("/reject")
	public ApiResponse<String> reject(@RequestParam Long requestId) throws LinkedInException {
		service.rejectRequest(requestId);
		return ApiResponse.success(null, "Request rejected");
	}
	
	@GetMapping("/pending")
	public ApiResponse<List<ConnectionRequest>> pending(@RequestParam Long userId) {
		return ApiResponse.success(service.pendingRequests(userId), "Pending requests");
	}
}
