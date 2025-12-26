package com.efarmkart.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.DTO.LoginRecord;
import com.efarmkart.app.DTO.UserDto;
import com.efarmkart.app.model.adminModel.AdminUser;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.adminService.AdminUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

	
	private final AdminUserService adminuser;
	
	private final PasswordEncoder passEncoder;
	
	private final  JwtUtil jwtUtil;
	
	
	private final AuthenticationManager authManager;
	
	

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<AdminUser>> register(@RequestBody AdminUser aduser){
		aduser.setPassword(passEncoder.encode(aduser.getPassword()));
		AdminUser Ad = adminuser.createAdminUser(aduser);
		ApiResponse<AdminUser> response = new ApiResponse<>("Admin created successfully", Ad, true);
		return ResponseEntity.ok(response);
	}

	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<UserDto>> login(@RequestBody LoginRecord loginRecord){
	
		
		
		try
		{
			Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(loginRecord.username(), loginRecord.password()));
			String token= jwtUtil.getToken(loginRecord.username());
			
			UserDto userDto= UserDto.builder().username(loginRecord.username()).token(token).build();
			
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(new ApiResponse<>("Login Success", userDto, true));
		}
		catch(AuthenticationException ex)
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>("Login Failed", null, false));
		}
		
		
	
	}
	
	
}
