package com.company.supportTicket.service;

import java.util.List;
import java.util.stream.Collectors;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;
import com.company.supportTicket.exception.InvalidTicketException;
import com.company.supportTicket.exception.TicketNotFoundException;
import com.company.supportTicket.model.Customer;
import com.company.supportTicket.model.SupportAgent;
import com.company.supportTicket.model.Ticket;
import com.company.supportTicket.repository.CustomerRepository;
import com.company.supportTicket.repository.SupportAgentRepository;
import com.company.supportTicket.repository.TicketRepository;
import com.company.supportTicket.util.TicketIdGenerator;
import com.company.supportTicket.validation.TicketValidator;

public class TicketServiceImpl implements TicketService {

	private final TicketRepository ticketRepository;
	private final CustomerRepository customerRepository;
	private final SupportAgentRepository agentRepository;
	private final TicketValidator ticketValidator;

	/**
	 * Constructor injection
	 * 
	 * @param ticketRepository
	 * @param customerRepository
	 * @param agentRepository
	 */
	public TicketServiceImpl(TicketRepository ticketRepository, CustomerRepository customerRepository,
			SupportAgentRepository agentRepository, TicketValidator ticketValidator) {
		super();
		this.ticketRepository = ticketRepository;
		this.customerRepository = customerRepository;
		this.agentRepository = agentRepository;
		this.ticketValidator = ticketValidator;
	}

	/**
	 * 1.
	 */
	@Override
	public Ticket createTicket(Ticket ticket) {
		// Validate ticket input
		ticketValidator.validateTicket(ticket);

		// Validate customer existence
		Customer customer = customerRepository.findById(ticket.getCustomerId())
				.orElseThrow(() -> new TicketNotFoundException("Customer not found" + ticket.getCustomerId()));

		// Validate customer account status
		if (!customer.isActive()) {
			throw new InvalidTicketException("Customer account is inactive");
		}

		// Set initial ticket status
		ticket.setStatus(TicketStatus.OPEN);
		
		// Generate ticket ID automatically
		ticket.setTicketId(TicketIdGenerator.generateTicketId());

		// Save ticket
		ticketRepository.save(ticket);

		return ticket;
	}

	/**
	 * 2.
	 */
	@Override
	public Ticket getTicketById(int ticketId) {

		return ticketRepository.findById(ticketId)
				.orElseThrow(() -> new TicketNotFoundException("Ticket not found: " + ticketId));
	}

	/**
	 * 3.
	 */
	@Override
	public List<Ticket> getAllTicket() {

		return ticketRepository.findAll();
	}

	/**
	 * 4.
	 */
	@Override
	public Ticket updateTicket(Ticket ticket) {

		getTicketById(ticket.getTicketId());
		ticketRepository.update(ticket);
		return ticket;
	}

	/**
	 * 5.
	 */
	@Override
	public Ticket assignTicket(int ticketId, int agentId) {

		Ticket ticket = getTicketById(ticketId);
		SupportAgent agent = agentRepository.findById(agentId)
				.orElseThrow(() -> new IllegalArgumentException("Support agent not found"));

		if (!agent.isAvailable()) {
			throw new IllegalArgumentException("Support agent is not available");
		}

		if (ticket.getStatus() == TicketStatus.CLOSED || ticket.getStatus() == TicketStatus.RESOLVED) {
			throw new IllegalArgumentException("Cannot assign a closed or resolved ticket");
		}

		ticket.setAssignedAgentId(agentId);
		ticket.setStatus(TicketStatus.IN_PROGRESS);

		ticketRepository.update(ticket);

		return ticket;
	}

	/**
	 * 6.
	 */
	@Override
	public Ticket updateTicketStatus(int ticketId, TicketStatus status) {

		Ticket ticket = getTicketById(ticketId);

		if (status == null) {
			throw new InvalidTicketException("Ticket status cannot be null");
		}

		ticket.setStatus(status);
		ticketRepository.update(ticket);

		return ticket;
	}

	/**
	 * 7.
	 */
	@Override
	public Ticket closeTicket(int ticketId) {

		Ticket ticket = getTicketById(ticketId);
		ticket.setStatus(TicketStatus.CLOSED);
		ticketRepository.update(ticket);
		return ticket;
	}

	/**
	 * 8.
	 */
	@Override
	public List<Ticket> searchTickets(String keyword) {

		if (keyword == null || keyword.trim().isEmpty()) {
			throw new InvalidTicketException("Search keyword cannot be empty");
		}
		return ticketRepository.findAll().stream()
				.filter(ticket -> ticket.getIssueTitle().toLowerCase().contains(keyword.trim().toLowerCase()))
				.collect(Collectors.toList());
	}

	/**
	 * 9.
	 */
	@Override
	public List<Ticket> getTicketByPriority(Priority priority) {

		return ticketRepository.findAll().stream().filter(ticket -> ticket.getPriority() == priority)
				.collect(Collectors.toList());
	}

	/**
	 * 10.
	 */
	@Override
	public List<Ticket> getTicketByStatus(TicketStatus status) {

		return ticketRepository.findAll().stream().filter(ticket -> ticket.getStatus() == status)
				.collect(Collectors.toList());
	}

}
