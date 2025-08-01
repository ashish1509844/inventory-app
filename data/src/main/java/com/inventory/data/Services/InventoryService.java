package com.inventory.data.Services;

import com.inventory.data.Model.Inventory;
import com.inventory.data.Model.Product;
import com.inventory.data.Model.Warehouse;
import com.inventory.data.Repository.InventoryRepository;
import com.inventory.data.Repository.ProductRepository;
import com.inventory.data.Repository.WarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public Inventory addInventory(Long productId, Long warehouseId, int quantity) {
        Product product = productRepository.findById(productId).orElse(null);
        Warehouse warehouse = warehouseRepository.findById(warehouseId).orElse(null);
        if (product == null || warehouse == null)
            return null;

        Inventory inventory = new Inventory();
        inventory.setProduct(product);
        inventory.setWarehouse(warehouse);
        inventory.setQuantity(quantity);
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public List<Inventory> getLowStockItems(int threshold) {
        return inventoryRepository.findByQuantityLessThan(threshold);
    }
}
