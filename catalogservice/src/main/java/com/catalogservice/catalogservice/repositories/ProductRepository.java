package com.catalogservice.catalogservice.repositories;

import com.catalogservice.catalogservice.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Ahmed
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
