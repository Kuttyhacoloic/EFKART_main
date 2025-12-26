package com.efarmkart.app.controller.adminController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.adminModel.Role;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.adminService.RoleService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/role")

public class RoleController {
	
	@Autowired
	private RoleService roleSevice;
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<Role>>> getAllRole(){
		try {
			List<Role> role = roleSevice.getAllRole();
			return ResponseEntity.ok(new ApiResponse<>("Roles found ", role, true));
			
		} catch (Exception e) {
			List<Role> role = roleSevice.getAllRole();
			return ResponseEntity.ok(new ApiResponse<>("No roles found ", null, false));
		}
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Role>> createRole(@RequestBody Role role){
		Role rl = roleSevice.createRole(role);
		ApiResponse<Role> response = new ApiResponse<>("Role created", rl, true);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Role>>> getRoleById(Long id){
		Optional<Role> response = roleSevice.getRoleById(id);
		if(response ==null) {
			throw new ResourceNotFoundException("Id not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id found", response, true));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Role>>> deleteById(Long id){
		Optional<Role> response = roleSevice.deleteAdminById(id);
		if(response == null) {
			throw new ResourceNotFoundException("Cannot able to delete");
		}
		return ResponseEntity.ok(new ApiResponse<>("Role Deleted", response , true));
	}
	

}
