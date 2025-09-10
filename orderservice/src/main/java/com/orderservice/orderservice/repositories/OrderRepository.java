
package com.orderservice.orderservice.repositories;

import com.orderservice.orderservice.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Ahmed
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long>{
    
}
