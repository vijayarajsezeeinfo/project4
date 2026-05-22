package com.example.GoldManagementApplication.Service;

import com.example.GoldManagementApplication.Model.Company;
import com.example.GoldManagementApplication.Model.Customer;
import com.example.GoldManagementApplication.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    private CompanyService companyService;

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(long id){
        return customerRepository.findById(id);
    }

    public Customer addCustomer(Customer customer){
        Company company=customer.getCompany();
        double totalNeed=customer.getGramsPerDesign()*customer.getQuantity();
//
        companyService.updateBalance(customer.getCompany(),totalNeed);
        return customerRepository.save(customer);
    }
}
