package com.company.supportTicket.repository;

import java.util.List;
import java.util.Optional;

import com.company.supportTicket.model.Customer;

public interface CustomerRepository {

	/**
	 * 1. Save a new customer
	 */
	void save(Customer customer);

	/**
	 * 2. Find customer using customer ID
	 */
	Optional<Customer> findById(int customerId);

	/**
	 * 3. Get all customers
	 */
	List<Customer> findAll();

	/**
	 * 4. Update existing customer
	 */
	void update(Customer customer);

	/**
	 * 5. Delete customer using ID
	 */
	void deleteById(int customerId);

	/**
	 * 6. Check whether customer exits
	 */
	boolean existsById(int customerId);

}
