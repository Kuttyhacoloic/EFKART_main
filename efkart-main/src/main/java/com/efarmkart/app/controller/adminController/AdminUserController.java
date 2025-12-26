package com.efarmkart.app.controller.adminController;

import java.lang.module.ResolutionException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.adminModel.AdminUser;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.adminService.AdminUserService;
import com.efarmkart.app.service.adminService.StoreHubTranferService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequestMapping("/api/AdminUser")
@RequiredArgsConstructor
public class AdminUserController {
	
	

   
	
	@Autowired 
	private AdminUserService adminuser;
	
	
	 @GetMapping("/token")
	    public CsrfToken csrfToken(CsrfToken token) {
	        return token;
	    }
	
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<AdminUser>>> getAllAdmin(){
		try {
			List<AdminUser> admin = adminuser.getAllAdmin();
			return ResponseEntity.ok(new ApiResponse<>("Admins found", admin, true));
			
		} catch (Exception e) {
			
			List<AdminUser> admin = adminuser.getAllAdmin();
			return ResponseEntity.ok(new ApiResponse<>("Admin not found", null, false));
		}
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<AdminUser>> createAdmin(@RequestBody AdminUser aduser){
		AdminUser Ad = adminuser.createAdminUser(aduser);
		ApiResponse<AdminUser> response = new ApiResponse<>("Admin created successfully", Ad, true);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<AdminUser>>> getById(@PathVariable Long id){
		Optional<AdminUser> response = adminuser.getAdminById(id);
		if(response == null) {
			throw new ResourceNotFoundException("id not found ");
		}
		return ResponseEntity.ok(new ApiResponse<>("id found ", response, true));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<AdminUser>>> deleteById1(@PathVariable Long id){
		Optional<AdminUser> response = adminuser.deleteAdminById(id);
		if(response == null) {
			throw new ResourceNotFoundException("cannot able to delete");
		}
		return ResponseEntity.ok(new ApiResponse<>("Admin Deleted", response, true));
	}

}
