package com.efarmkart.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.efarmkart.app.model.Farmer;
import com.efarmkart.app.model.Product;
import com.efarmkart.app.model.darkHubModel.DarkHub;

import jakarta.transaction.Transactional;

@Repository

public interface ProductRepository extends JpaRepository<Product, Long> {

	Product getByName(String name);

	Product findByCode(String code);
	
	 @Modifying
	    @Transactional
	    @Query("UPDATE Product p SET p.status = :status WHERE p.id = :id")
	    int updateProductStatus(@Param("id") Long id, @Param("status") String status);
}
