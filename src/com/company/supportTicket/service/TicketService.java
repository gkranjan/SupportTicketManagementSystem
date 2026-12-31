package com.company.supportTicket.service;

import java.util.List;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;
import com.company.supportTicket.model.Ticket;

public interface TicketService {

	/**
	 * 1. Create a new support ticket
	 */
	Ticket createTicket(Ticket ticket);

	/**
	 * 2. Find ticket using ticket ID
	 */
	Ticket getTicketById(int ticketId);

	/**
	 * 3. Get all support tickets
	 */
	List<Ticket> getAllTicket();

	/**
	 * 4. Update existing ticket
	 */
	Ticket updateTicket(Ticket ticket);

	/**
	 * 5. Assign ticket to a support agent
	 */
	Ticket assignTicket(int ticketId, int agentId);

	/**
	 * 6. Update ticket status
	 */
	Ticket updateTicketStatus(int ticketId, TicketStatus status);

	/**
	 * 7. Close a support ticket
	 */
	Ticket closeTicket(int ticketId);

	/**
	 * 8. Search tickets using issue title
	 */
	List<Ticket> searchTickets(String keyword);

	/**
	 * 9. Filter tickets using priority
	 */
	List<Ticket> getTicketByPriority(Priority priority);

	/**
	 * 10. Filter ticket using status
	 */
	List<Ticket> getTicketByStatus(TicketStatus status);
}
