package com.efarmkart.app.controller.darkHubController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.darkHubModel.Consignment;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.ConsignmentService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/consignment")
public class ConsignmentController {


	@Autowired
	private ConsignmentService consignment;
	
	@GetMapping("all")
	public ResponseEntity<ApiResponse<List<Consignment>>> getAll(){
		try {
			List<Consignment> response = consignment.getAllConsignment();
			return ResponseEntity.ok(new ApiResponse<>("Consignments found ", response, true));
			
		} catch (Exception e) {
			List<Consignment> response = consignment.getAllConsignment();
			return ResponseEntity.ok(new ApiResponse<>("consignments not found", null, false));
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Consignment>>> getById(@PathVariable Long id){
		Optional<Consignment> response = consignment.getById(id);
		if(response == null) {
			throw new ResourceNotFoundException("Id not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id found", response , true));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Consignment>> createConsignment(@RequestBody Consignment con){
		Consignment res = consignment.createConsignment(con);
		ApiResponse<Consignment> response = new ApiResponse<>("created sucssfully", res, true);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Consignment>>> deleteById(@PathVariable Long id){
		Optional<Consignment> reponse = consignment.delete(id);
		if(reponse ==  null) {
			throw new ResourceNotFoundException("No id found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id delted ", reponse, true));
	}
}
