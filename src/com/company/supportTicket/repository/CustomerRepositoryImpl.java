package com.company.supportTicket.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.company.supportTicket.database.TicketDatabase;
import com.company.supportTicket.model.Customer;

public class CustomerRepositoryImpl implements CustomerRepository {

	/**
	 * 1.
	 */
	@Override
	public void save(Customer customer) {
		TicketDatabase.customerDB.put(customer.getCustomerId(), customer);
	}

	/**
	 * 2.
	 */
	@Override
	public Optional<Customer> findById(int customerId) {

		return Optional.ofNullable(TicketDatabase.customerDB.get(customerId));
	}

	/**
	 * 3.
	 */
	@Override
	public List<Customer> findAll() {

		return new ArrayList<Customer>(TicketDatabase.customerDB.values());
	}

	/**
	 * 4.
	 */
	@Override
	public void update(Customer customer) {

		TicketDatabase.customerDB.put(customer.getCustomerId(), customer);
	}

	/**
	 * 5.
	 */
	@Override
	public void deleteById(int customerId) {
		TicketDatabase.customerDB.remove(customerId);
	}

	/**
	 * 6.
	 */
	@Override
	public boolean existsById(int customerId) {

		return TicketDatabase.customerDB.containsKey(customerId);
	}

}
