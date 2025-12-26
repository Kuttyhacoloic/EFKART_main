package com.efarmkart.app.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {

	private String username;
	private String role;
	private String token;
	

}
