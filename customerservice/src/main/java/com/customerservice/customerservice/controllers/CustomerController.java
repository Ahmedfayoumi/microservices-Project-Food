package com.customerservice.customerservice.controllers;

import com.customerservice.customerservice.models.Customer;
import com.customerservice.customerservice.services.CustomerService;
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
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/")
    public ResponseEntity<List<Customer>> showAllItems() {
        List<Customer> customers = this.customerService.getAllCustomers();
        return new ResponseEntity(customers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getItemById(@PathVariable Long id) {
        Customer retrievedCustomer = this.customerService.getCustomerById(id);
        return new ResponseEntity<>(retrievedCustomer, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Customer> addItem(@RequestBody Customer product) {
        Customer newCustomer = this.customerService.addCustomer(product);
        return new ResponseEntity<>(newCustomer, HttpStatus.CREATED);
    }

}
