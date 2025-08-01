package com.inventory.data.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.data.Model.Inventory;
import com.inventory.data.Model.Product;
import com.inventory.data.Model.Warehouse;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByProduct(Product product);

    List<Inventory> findByWarehouse(Warehouse warehouse);

    List<Inventory> findByQuantityLessThan(int threshold);
}
