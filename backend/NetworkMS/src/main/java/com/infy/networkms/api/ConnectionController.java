package com.infy.networkms.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.networkms.service.ConnectionServiceImpl;
import com.infy.networkms.dto.ApiResponse;
import com.infy.networkms.dto.ResponseDTO;
import com.infy.networkms.exception.LinkedInException;

import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/v1/connections")
@Validated
public class ConnectionController {

	@Autowired
    private ConnectionServiceImpl service;

    @GetMapping
    public ApiResponse<ResponseDTO> viewConnections(
            @RequestParam @NotNull Long userId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String industry,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "strength") String sortBy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ApiResponse.success(
                service.viewConnections(
                        userId, keyword, industry,
                        location, sortBy, page, size),
                "Connections fetched");
    }

    @GetMapping("/suggestions")
    public ApiResponse<ResponseDTO> suggestions(
            @RequestParam @NotNull Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) throws LinkedInException {

        return ApiResponse.success(
                service.peopleYouMayKnow(userId, page, size),
                "People you may know");
    }

    @GetMapping("/mutual")
    public ApiResponse<ResponseDTO> mutual(
            @RequestParam @NotNull Long userId,
            @RequestParam @NotNull Long targetUserId) {

        return ApiResponse.success(
                service.mutualConnections(userId, targetUserId),
                "Mutual connections");
    }
}