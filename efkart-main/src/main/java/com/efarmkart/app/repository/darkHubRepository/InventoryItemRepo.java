package com.efarmkart.app.repository.darkHubRepository;

import com.efarmkart.app.model.darkHubModel.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryItemRepo extends JpaRepository<InventoryItem, Long> {

    List<InventoryItem> findByCondition(String condition);

    InventoryItem findByProductName(String productName);

    InventoryItem findByProductCode(String productCode);
}
