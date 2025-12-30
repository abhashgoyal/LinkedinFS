package com.infy.networkms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConnectionDTO {
    private Long id;
    private String fullName;
    private String jobTitle;
    private String industry;
    private String location;
    private String profilePhotoUrl;
}