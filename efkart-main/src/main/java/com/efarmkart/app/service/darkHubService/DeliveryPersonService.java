package com.efarmkart.app.service.darkHubService;

import java.util.List;
import java.util.Optional;

import com.efarmkart.app.repository.darkHubRepository.InventoryItemRepo;
import com.efarmkart.app.repository.darkHubRepository.ReportRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.efarmkart.app.EfarmkartApplication;
import com.efarmkart.app.model.darkHubModel.DeliveryPerson;
import com.efarmkart.app.model.darkHubModel.Order;
import com.efarmkart.app.repository.darkHubRepository.DeliveryPersonRepo;

@Service
public class DeliveryPersonService {

  //  private ReportRepo reportRepo;

    private  EfarmkartApplication efarmkartApplication;
	
	@Autowired
	private DeliveryPersonRepo deliveryperosonRepo;

  
    
    public List<DeliveryPerson> getAll(){
    	return deliveryperosonRepo.findAll();
    }
    
    public DeliveryPerson createDelivery(DeliveryPerson deliveryPerson) {
    	return deliveryperosonRepo.save(deliveryPerson);
    }
    
    public Optional<DeliveryPerson> findPersonById(Long id) {
    	return deliveryperosonRepo.findById(id);
    }
    
    public List<DeliveryPerson> findPersonByStatus(String status){
    	return deliveryperosonRepo.findAll();
    }
    
    public DeliveryPerson findByVechicalId(String vehicleNumber) {
    	return deliveryperosonRepo.findByVehicleNumber(vehicleNumber);
    }
    
    public Optional<DeliveryPerson> deletePerson(Long id) {
    	deliveryperosonRepo.deleteById(id);
		return null;
    }
}