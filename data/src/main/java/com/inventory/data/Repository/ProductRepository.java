package com.inventory.data.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.data.Model.Product;
import com.inventory.data.Model.Warehouse;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByName(String name);

    List<Product> findByWarehouse(Warehouse warehouse);

    List<Product> findByQuantityGreaterThan(int quantity);
}
