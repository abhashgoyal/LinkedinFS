package com.infy.networkms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FollowerDTO {
	
	private Long id;

    private Long followerId;
    private Long followedId;
}
