package com.inventory.data.Controller;

import com.inventory.data.Model.Inventory;
import com.inventory.data.Services.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping
    public Inventory addInventory(@RequestParam Long productId,
            @RequestParam Long warehouseId,
            @RequestParam int quantity) {
        return inventoryService.addInventory(productId, warehouseId, quantity);
    }

    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    @GetMapping("/low-stock")
    public List<Inventory> getLowStock(@RequestParam int threshold) {
        return inventoryService.getLowStockItems(threshold);
    }
}
