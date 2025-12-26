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
import com.efarmkart.app.model.darkHubModel.DeliveryPerson;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.DeliveryPersonService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/all/deliveryPerson")
public class DeliveryPersonController {
	
	@Autowired
	private DeliveryPersonService delivery;
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<DeliveryPerson>>> getAll(){
		try {
			List<DeliveryPerson> response = delivery.getAll();
			return ResponseEntity.ok(new ApiResponse<>("Delivery persons found", response, true));
			
		} catch (Exception e) {
			List<DeliveryPerson> reponse = delivery.getAll();
			return ResponseEntity.ok(new ApiResponse<>("Delivery persons not found", null, false));
		}
		
	}
	
	@GetMapping("/{status}")
	public ResponseEntity<ApiResponse<List<DeliveryPerson>>> getByStatus(@RequestBody String status){
		List<DeliveryPerson>  response =  delivery.findPersonByStatus(status);
		if(response == null) {
			throw new ResourceNotFoundException("Not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Delivery persons ", response, true));
	}

	@GetMapping("/personId/{id}")
	public ResponseEntity<ApiResponse<Optional<DeliveryPerson>>> getByPersonId(@PathVariable Long id){
		Optional<DeliveryPerson> response = delivery.findPersonById(id);
		if(response == null) {
			throw new ResourceNotFoundException("Delivery person not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Delivery person found ", response, true));
	}
	
	@GetMapping("vechical/{vehicleNumber}")
	public ResponseEntity<ApiResponse<DeliveryPerson>> getByVnumber(@PathVariable String vehicleNumber){
		DeliveryPerson response = delivery.findByVechicalId(vehicleNumber);
		if(response == null ) {
			throw new ResourceNotFoundException("vehicleNumber not found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Vehiclenumber found", response, true));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<DeliveryPerson>> createDelivery(DeliveryPerson deliveryPerson){
		DeliveryPerson res = delivery.createDelivery(deliveryPerson);
		ApiResponse<DeliveryPerson> response = new ApiResponse<>("Delivery person creaed", res, true);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<DeliveryPerson>>> deleteById(@PathVariable Long id){
		Optional<DeliveryPerson> response = delivery.deletePerson(id);
		if(response == null) {
			throw new ResourceNotFoundException("No Id found");
		}
		return ResponseEntity.ok(new ApiResponse<>("Id deleted",response , true));
	}
	
}
