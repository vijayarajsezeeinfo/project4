package com.example.GoldManagementApplication.Service;

import com.example.GoldManagementApplication.Model.Company;
import com.example.GoldManagementApplication.Model.Customer;
import com.example.GoldManagementApplication.Repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {
    @Autowired
    CompanyRepository companyRepository;

    public Company addCompany(Company company){
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies(){
        return companyRepository.findAll();
    }

    public Optional<Company> getCompanyById(long id){
        return companyRepository.findById(id);
    }


    //updating balance for company when customer is buying
    public Company updateBalance(Company company, double usedGrams){
        double fees=(company.getFeesPerGram()/100)*usedGrams;
        double wastage=(company.getWastagePerGram()/100)*usedGrams;
        double totalDeductions=usedGrams+fees+wastage;
        double balance=company.getBalanceGrams()-totalDeductions;
        company.setBalanceGrams(balance);

        return companyRepository.save(company);
    }
}
