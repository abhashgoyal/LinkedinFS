package com.infy.networkms.dto;

import com.infy.networkms.entity.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConnectionRequestDTO {
	private Long id;

    private Long requesterId;
    private Long receiverId;
    private RequestStatus status;
}
