package com.company.supportTicket.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.company.supportTicket.database.TicketDatabase;
import com.company.supportTicket.model.Ticket;

/**
 * Implements ticket data operations using HashMap storage
 */
public class TicketRepositoryImpl implements TicketRepository {

	/**
	 * 1. Saves a new ticket
	 */
	@Override
	public void save(Ticket ticket) {

		TicketDatabase.ticketDB.put(ticket.getTicketId(), ticket);
	}

	/**
	 * 2. Finds a ticket by its ID
	 */
	@Override
	public Optional<Ticket> findById(int ticketId) {

		return Optional.ofNullable(TicketDatabase.ticketDB.get(ticketId));
	}

	/**
	 * 3. Retrieves all tickets
	 */
	@Override
	public List<Ticket> findAll() {

		return new ArrayList<Ticket>(TicketDatabase.ticketDB.values());
	}

	/**
	 * 4. Updates an existing ticket
	 */
	@Override
	public void update(Ticket ticket) {

		TicketDatabase.ticketDB.put(ticket.getTicketId(), ticket);
	}

	/**
	 * 5. Deletes a ticket by its ID
	 */
	@Override
	public void deleteById(int ticketId) {

		TicketDatabase.ticketDB.remove(ticketId);
	}

	/**
	 * 6. Checks whether a ticket exists
	 */
	@Override
	public boolean existsById(int ticketId) {

		return TicketDatabase.ticketDB.containsKey(ticketId);
	}

}
