
package com.customerservice.customerservice.services;

import com.customerservice.customerservice.models.Customer;
import com.customerservice.customerservice.repositories.CustomerRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Ahmed
 */
@Service
public class CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return this.customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return this.customerRepository.findById(id).get();
    }

    public Customer addCustomer(Customer customer) {
        return this.customerRepository.save(customer);
    }
}
