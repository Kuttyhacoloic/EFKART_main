package com.efarmkart.app.controller.adminController;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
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
import com.efarmkart.app.model.adminModel.StoreHubTransfer;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.adminService.StoreHubTranferService;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/storeTransfer")
public class StoreTransferController {
	
	@Autowired
	private StoreHubTranferService stTransfer;
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<StoreHubTransfer>>> getAll(){
		try {
			List<StoreHubTransfer> response = stTransfer.getAllTranser();
			return ResponseEntity.ok(new ApiResponse<>("Transfers found", response, true));
		} catch (Exception e) {
			List<StoreHubTransfer> response = stTransfer.getAllTranser();
			return ResponseEntity.ok(new ApiResponse<>("Tranfers not found ", null, false));
		}
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<StoreHubTransfer>> createTransfer(@RequestBody StoreHubTransfer storehubtransfer){
		StoreHubTransfer st = stTransfer.createHubTransfer(storehubtransfer);
		ApiResponse<StoreHubTransfer> response = new ApiResponse<>("created succusfully", st, true);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<StoreHubTransfer>>> getById(Long id){
		Optional<StoreHubTransfer> reponse = stTransfer.getTranferById(id);
		if(reponse == null ) {
			throw new ResourceNotFoundException("Id not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id found", reponse, true));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<StoreHubTransfer>>> deleteById(@PathVariable Long id){
		Optional<StoreHubTransfer> response = stTransfer.deleteStoreHubTransferById(id);
		if(response ==  null) {
			throw new ResourceNotFoundException("cannot able to delete");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id deleted sucussfully", response, true));
	}
}
