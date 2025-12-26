package com.efarmkart.app.controller.darkHubController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.darkHubModel.DarkHub;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.DarkhubService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/darkHub")
public class DarkHubController {
	
	@Autowired
	private DarkhubService darkHub;

	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<DarkHub>>> getAll(){
		try {
			List<DarkHub> response = darkHub.getAllHub();
			return ResponseEntity.ok(new ApiResponse<>("Hub found ", response , true));
			
		} catch (Exception e) {
			List<DarkHub> response = darkHub.getAllHub();
			return ResponseEntity.ok(new ApiResponse<>("Hub not found", null, false));
			
		}
	}
	
	@GetMapping("/{status}")
	public ResponseEntity<ApiResponse<List<DarkHub>>> getByStatus(Boolean status){
		List<DarkHub> resonse = darkHub.getByStatus(status);
		if(resonse == null) {
			throw new ResourceNotFoundException("Not found ");
		}
		return ResponseEntity.ok(new ApiResponse<>("Status found", resonse, true));
		
	}
	
	@GetMapping("/{name}")
	public ResponseEntity<ApiResponse<Optional<DarkHub>>> getHubByName(String name){
		Optional<DarkHub> response = darkHub.getByHubName(name);
		if(response == null) {
			throw new ResourceNotFoundException("Hub name not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Hub found",response, true));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<DarkHub>> createHub(@RequestBody DarkHub Dh){
		DarkHub drk = darkHub.createHub(Dh);
		ApiResponse<DarkHub> response = new ApiResponse<DarkHub>("Hub created ", drk, true);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{name}/escalate")
	public ResponseEntity<ApiResponse<DarkHub>> escalateDarkHub(@PathVariable String name, 
			@RequestBody  boolean isActive){
		
		DarkHub update = darkHub.updateHub(name , isActive);
		ApiResponse<DarkHub> response  = new ApiResponse<>("Hub name Upated", update, true);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<DarkHub>>> deleteById(Long id){
		Optional<DarkHub> response = darkHub.deleteById(id);
		if(response ==  null ) {
			throw new ResourceNotFoundException("Cannot able to delete");
		}
		return ResponseEntity.ok(new ApiResponse<>("id deleted", response, true));
	}
 }






