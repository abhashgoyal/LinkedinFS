package com.infy.recruitmentms.dto;

import java.time.LocalDateTime;

import com.sun.net.httpserver.Authenticator.Success;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
	
	private boolean success;
	private String message;
	private T data;
	private LocalDateTime timeStamp = LocalDateTime.now();
	
	public static <T> ApiResponse<T> success(String message , T data){
		return new ApiResponse<>(true,message,data,LocalDateTime.now());
	}
	
	public static <T> ApiResponse<Object> error(String message){
		return new ApiResponse<>(false,message,null,LocalDateTime.now());
	}
	
	

}
