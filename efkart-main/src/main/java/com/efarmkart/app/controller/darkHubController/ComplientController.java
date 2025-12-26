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

import com.efarmkart.app.DTO.EscalationRequest;
import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.darkHubModel.Complaint;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.ComplaintService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/complient")
public class ComplientController {

	@Autowired
	private ComplaintService complaint;
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<Complaint>>> getAll(){
		try {
			List<Complaint> com = complaint.getAllComplaints();
			return ResponseEntity.ok(new ApiResponse<>("Compalint found ", com, true));
			
		} catch (Exception e) {
			List<Complaint> com =  complaint.getAllComplaints();
			return ResponseEntity.ok(new ApiResponse<>("Complaint not found", null, false));
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Complaint>>> getById(Long id){
		Optional<Complaint> response = complaint.getComplaintById(id);
		if(response == null) {
			throw new ResourceNotFoundException("Complaint Id not found ");
		}
		return ResponseEntity.ok(new ApiResponse<>("Complaint id found", response, true));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<Complaint>> createComplaint(@RequestBody Complaint com){
		Complaint complaintManege = complaint.registerComplaint(com);
		ApiResponse<Complaint> response = new ApiResponse<>("created ", complaintManege, true);
		return ResponseEntity.ok(response);
		
	}
	
	@GetMapping("/status")
	public ResponseEntity<ApiResponse<List<Complaint>>> getComplaintByStatus(String status){
		List<Complaint> com = complaint.getComplaintsByStatus(status);
		ApiResponse<List<Complaint>> response = new ApiResponse<>("found", com, true);
		return ResponseEntity.ok(response);
		
	}
	
	@PutMapping("/{id}/updateStatus")
	 public ResponseEntity<Complaint> updateComplaintStatus(
		@PathVariable Long id,
		@RequestBody String newStatus){
		

       Complaint updatedComplaint = complaint.updateComplaintStatus(id, newStatus);
       ApiResponse<Complaint> response = new ApiResponse<>("update sucussfully", updatedComplaint , true ); 
       return ResponseEntity.ok(updatedComplaint);
		
	}
	
	@PutMapping("/{id}/escalate")
	public ResponseEntity<Complaint> escalateComplaint(
	        @PathVariable Long id,
	        @RequestBody EscalationRequest request) {

	    Complaint escalatedComplaint = complaint.escalateComplaint(id, request.getReason());
	    return ResponseEntity.ok(escalatedComplaint);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Complaint>>> deleteById(@PathVariable Long id){
		Optional<Complaint> response = complaint.deleteComplaint(id);
		if(response == null) {
			throw new ResourceNotFoundException("connot able to delete");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id delete sucussfully", response , true));
	}
	
}
	
	
