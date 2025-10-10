package com.orderservice.orderservice.services;

import com.orderservice.orderservice.VO.Customer;
import com.orderservice.orderservice.VO.ResponseTemplateVO;
import com.orderservice.orderservice.models.Order;
import com.orderservice.orderservice.repositories.OrderRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author Ahmed
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Order> getAllOrders() {
        return this.orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return this.orderRepository.findById(id).get();
    }

    public Order addOrder(Order order) {
        return this.orderRepository.save(order);
    }

    public ResponseTemplateVO getOrderWithCustomerByOrderId(Long orderId) {
        Order order = this.getOrderById(orderId);
        Customer customer = this.restTemplate.getForObject("http://localhost:9002/customers/id/" + order.getCustomer_id(), Customer.class);
        ResponseTemplateVO vo = new ResponseTemplateVO();
        vo.setOrder(order);
        vo.setCustomer(customer);
        return vo;
    }
}
