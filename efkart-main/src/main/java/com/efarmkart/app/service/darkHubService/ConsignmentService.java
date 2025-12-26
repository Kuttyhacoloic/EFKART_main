package com.efarmkart.app.service.darkHubService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efarmkart.app.model.darkHubModel.Consignment;
import com.efarmkart.app.repository.darkHubRepository.ConsignmentRepo;

@Service
public class ConsignmentService {

	@Autowired
	private ConsignmentRepo consignmentRepo;
	
	public List<Consignment> getAllConsignment(){
		return consignmentRepo.findAll();
	}
	
	public Consignment createConsignment(Consignment consignment) {
		return consignmentRepo.save(consignment);
	}
	
	public Optional<Consignment> getById(Long id){
		return consignmentRepo.findById(id);
	}
	
	public Optional<Consignment> delete(Long id) {
		consignmentRepo.deleteById(id);
		return null;
	}
	
}
