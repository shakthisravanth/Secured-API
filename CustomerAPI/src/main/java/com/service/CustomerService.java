package com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.model.Customer;
import com.repository.CustomerRepository;
import org.springframework.security.access.prepost.PreAuthorize;


@Service
public class CustomerService {

		private final CustomerRepository repo;

		public CustomerService(CustomerRepository repo) {
				this.repo = repo;
		}

		public Customer save(Customer c) {
				return repo.save(c);
		}

		public List<Customer> getAll() {
				return repo.findAll();
		}

		public Customer getById(Integer id) {
				return repo.findById(id).orElse(null);
		}

		public Customer update(Integer id, Customer c) {
				c.setId(id);
				return repo.save(c);
		}

		@PreAuthorize("hasRole('ADMIN')")
		public void delete(Integer id) {
				repo.deleteById(id);
		}
}