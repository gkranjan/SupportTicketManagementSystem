package com.company.supportTicket.repository;

import java.util.List;
import java.util.Optional;

import com.company.supportTicket.model.Ticket;

/**
 * Defines data access operations for support tickets.
 */
public interface TicketRepository {

	/**
	 * 1. Saves a new ticket
	 */
	void save(Ticket ticket);

	/**
	 * 2. Finds a ticket using its ID
	 */
	Optional<Ticket> findById(int ticketId);

	/**
	 * 3. Retrieves all tickets
	 */
	List<Ticket> findAll();

	/**
	 * 4. Updates an existing ticket
	 */
	void update(Ticket ticket);

	/**
	 * 5. Deletes a ticket using its ID
	 */
	void deleteById(int ticketId);

	/**
	 * 6. Checks whether a ticket exists
	 */
	boolean existsById(int ticketId);

}
