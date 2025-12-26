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
import com.efarmkart.app.model.darkHubModel.InventoryItem;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.InventoryItemService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryItemController {
	
	@Autowired
	private InventoryItemService inventory;

	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<InventoryItem>>> getAll(){
		try {
			List<InventoryItem> response = inventory.getAlliteam();
			return ResponseEntity.ok(new ApiResponse<>("Items found", response, true));
			
		} catch (Exception e) {
			List<InventoryItem> response =  inventory.getAlliteam();
			return ResponseEntity.ok(new ApiResponse<>("Items not found", null, false));
			
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<InventoryItem>>> getById(@PathVariable Long id){
		Optional<InventoryItem> res = inventory.findItemById(id);
		if(res == null) {
			throw new ResourceNotFoundException("Id Not Found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id found", res , true ));
	}
	
	@GetMapping("/condition/{condition}")
	public ResponseEntity<ApiResponse<List<InventoryItem>>> findByCondition(@PathVariable String condition){
		List<InventoryItem> res = inventory.findByCondition(condition);
		if(res == null) {
			throw new ResourceNotFoundException("Not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Items found", res , true));
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<ApiResponse<InventoryItem>> findByName(@PathVariable String productName){
		InventoryItem res = inventory.findByProductName(productName);
		if(res == null) {
			throw new ResourceNotFoundException("Not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Items found", res , true));
	}
	
	@GetMapping("/code/{code}")
	public ResponseEntity<ApiResponse<InventoryItem>> findByCode(@PathVariable String productCode){
		InventoryItem res = inventory.findByProductCode(productCode);
		if(res == null) {
			throw new ResourceNotFoundException("Not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Items found", res , true));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<InventoryItem>> createItem(@RequestBody InventoryItem inventoryIteam){
		
		InventoryItem res = inventory.createItem(inventoryIteam);
		ApiResponse<InventoryItem> response = new ApiResponse<>("Item Created ", res, true);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Consignment>> deleteById(@PathVariable Long id){
		Consignment reponse = inventory.deleteById(id);
		if(reponse ==  null) {
			throw new ResourceNotFoundException("No id found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id delted ", reponse, true));
	}
	
}
