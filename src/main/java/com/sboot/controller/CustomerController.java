package com.sboot.controller;


import com.sboot.entity.Customer;
import com.sboot.repository.CustomerRepository;
import com.sboot.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*") // Allow frontend access
public class CustomerController {


	
	@Autowired
	CustomerRepository CustomerRepository;

    
    // 1. Create or Add a new customer
    @PostMapping("/create")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        Customer savedCustomer = CustomerRepository.save(customer);
        return ResponseEntity.ok(savedCustomer);
    }
 
    // 2. Get all customers
    @GetMapping("/all")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = CustomerRepository.findAll();
        return ResponseEntity.ok(customers);
    }
 
    // 3. Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = CustomerRepository.findById(id);
        return customer.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }
 
    // 4. Update customer
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
        Optional<Customer> optionalCustomer = CustomerRepository.findById(id);
        if (optionalCustomer.isPresent()) {
            Customer customer = optionalCustomer.get();
            customer.setCustomerName(updatedCustomer.getCustomerName());
            customer.setCustomerEmail(updatedCustomer.getCustomerEmail());
            customer.setCustomerMobile(updatedCustomer.getCustomerMobile());
            customer.setCustomerAddress(updatedCustomer.getCustomerAddress());
            CustomerRepository.save(customer);
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
 
    // 5. Delete customer
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        if (CustomerRepository.existsById(id)) {
        	CustomerRepository.deleteById(id);
            return ResponseEntity.ok("Customer with ID " + id + " deleted successfully.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
 
    // 6. Search customer by name
    @GetMapping("/name")
    public ResponseEntity<?> searchCustomerByName(@RequestParam String name) {
        Optional<Customer> customer = CustomerRepository.findByCustomerName(name);
        return customer.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
}
}
