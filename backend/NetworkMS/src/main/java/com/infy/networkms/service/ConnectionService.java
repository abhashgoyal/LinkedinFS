package com.infy.networkms.service;

import com.infy.networkms.dto.ResponseDTO;
import com.infy.networkms.exception.LinkedInException;

public interface ConnectionService {
	
	ResponseDTO viewConnections(Long userId, String keyword, String industry, String location, String sortBy, int page, int size);
	ResponseDTO peopleYouMayKnow(Long userId, int page, int size) throws LinkedInException;
	ResponseDTO mutualConnections(Long userId, Long targetUserId);
}
