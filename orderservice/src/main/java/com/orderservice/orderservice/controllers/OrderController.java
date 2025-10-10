package com.orderservice.orderservice.controllers;

import com.orderservice.orderservice.VO.ResponseTemplateVO;
import com.orderservice.orderservice.models.Order;
import com.orderservice.orderservice.services.OrderService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Ahmed
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/")
    public ResponseEntity<List<Order>> showAllOrders() {
        List<Order> orders = this.orderService.getAllOrders();
        return new ResponseEntity(orders, HttpStatus.OK);
    }

    
    @GetMapping("/id/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order retrievedOrder = this.orderService.getOrderById(id);
        return new ResponseEntity<>(retrievedOrder, HttpStatus.OK);
    }
     
    @GetMapping("/{id}")
    public ResponseEntity<ResponseTemplateVO> getOrderWithCustomerByOrderId(@PathVariable("id") Long orderId) {
        ResponseTemplateVO vo = this.orderService.getOrderWithCustomerByOrderId(orderId);
        return new ResponseEntity<>(vo, HttpStatus.OK);
    }
    
    @PostMapping("/add")
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        Order newOrder = this.orderService.addOrder(order);
        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
    }

}
