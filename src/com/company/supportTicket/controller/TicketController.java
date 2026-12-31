package com.company.supportTicket.controller;

import java.util.List;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;
import com.company.supportTicket.model.Ticket;
import com.company.supportTicket.service.TicketService;

public class TicketController {

	private final TicketService ticketService;

	/**
	 * Constructor injection
	 * 
	 * @param ticketService
	 */
	public TicketController(TicketService ticketService) {
		super();
		this.ticketService = ticketService;
	}

	/**
	 * 1. Create a new ticket
	 */
	public Ticket createTicket(Ticket ticket) {

		return ticketService.createTicket(ticket);
	}

	/**
	 * 2. Get ticket by ID
	 */
	public Ticket getTicketById(int ticketId) {
		return ticketService.getTicketById(ticketId);
	}

	/**
	 * 3. Get all tickets
	 * 
	 * @return
	 */
	public List<Ticket> getAllTickets() {
		return ticketService.getAllTicket();
	}

	/**
	 * 4. Update ticket
	 */
	public Ticket updateTicket(Ticket ticket) {
		return ticketService.updateTicket(ticket);
	}

	/**
	 * 5. Assign ticket to support agent
	 */
	public Ticket assignTicket(int ticketId, int agentId) {
		return ticketService.assignTicket(ticketId, agentId);
	}

	/**
	 * 6. Update ticket status
	 */
	public Ticket updateTicketStatus(int ticketId, TicketStatus status) {
		return ticketService.updateTicketStatus(ticketId, status);
	}

	/**
	 * 7. Close ticket
	 */
	public Ticket closeTicket(int ticketId) {
		return ticketService.closeTicket(ticketId);
	}

	/**
	 * 8. Search tickets
	 */

	public List<Ticket> searchTickets(String keyword) {
		return ticketService.searchTickets(keyword);
	}

	/**
	 * 9. Filter tickets by priority
	 */
	public List<Ticket> getTicketByPriority(Priority priority) {
		return ticketService.getTicketByPriority(priority);
	}

	/**
	 * 10. Filter ticket by status
	 */
	public List<Ticket> getTicketByStatus(TicketStatus status) {
		return ticketService.getTicketByStatus(status);
	}

}
