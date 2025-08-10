package com.tnsif.customerservice.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.customerservice.repository.CustomerRepository;

import com.tnsif.customerservice.repository.CustomerRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerService {
	
	@Autowired
	private CustomerRepository repo;
	
	//to get all the records from table
	public List<CustomerRepository> listAll(){
		return repo.findAll();
		
	}
	
	//save the record
	public void save(CustomerRepository c) {
		repo.save(c);
	}
	
	
	//to call a specific record 
	public CustomerRepository get(Integer cid) { 
		return repo.findAll(cid).get(); 
	}
	
	//delete particular record with id
	public void delete(Integer cid) {
		repo.deleteById(cid);
	}
	
	//for update
	public void update(CustomerRepository c) {
		repo.save(c);
	}

}
