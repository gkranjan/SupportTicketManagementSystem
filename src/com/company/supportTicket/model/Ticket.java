package com.company.supportTicket.model;

import java.time.LocalDateTime;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;

/**
 * Represents a support ticket raised by a customer
 */
public class Ticket {

	private int ticketId;
	private int customerId;
	private String issueTitle;
	private String describtion;
	private Priority priority;
	private TicketStatus status;
	private int assignedAgentId;
	private LocalDateTime createdAt;

	/**
	 * Default constructor
	 */
	public Ticket() {

	}

	/**
	 * Parameterized constructor
	 * 
	 * @param ticketId
	 * @param customerId
	 * @param issueTitle
	 * @param describtion
	 * @param priority
	 * @param status
	 * @param assignedAgentId
	 * @param createdAt
	 */
	public Ticket(int ticketId, int customerId, String issueTitle, String describtion, Priority priority,
			TicketStatus status, int assignedAgentId, LocalDateTime createdAt) {
		super();
		this.ticketId = ticketId;
		this.customerId = customerId;
		this.issueTitle = issueTitle;
		this.describtion = describtion;
		this.priority = priority;
		this.status = status;
		this.assignedAgentId = assignedAgentId;
		this.createdAt = createdAt;
	}

	/**
	 * Getter & Setter
	 * 
	 * @return
	 */
	// Returns ticket ID
	public int getTicketId() {
		return ticketId;
	}

	// Updates ticket ID
	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	// Returns customer ID
	public int getCustomerId() {
		return customerId;
	}

	// Updates customer ID
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	// Returns issue title
	public String getIssueTitle() {
		return issueTitle;
	}

	// Updates issue title
	public void setIssueTitle(String issueTitle) {
		this.issueTitle = issueTitle;
	}

	// Returns issue description
	public String getDescribtion() {
		return describtion;
	}

	// Updates issue description
	public void setDescribtion(String describtion) {
		this.describtion = describtion;
	}

	// Returns ticket priority
	public Priority getPriority() {
		return priority;
	}

	// Updates ticket priority
	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	// Returns ticket status
	public TicketStatus getStatus() {
		return status;
	}

	// Updates ticket status
	public void setStatus(TicketStatus status) {
		this.status = status;
	}

	// Returns assigned agent ID
	public int getAssignedAgentId() {
		return assignedAgentId;
	}

	// Updates assigned agent ID
	public void setAssignedAgentId(int assignedAgentId) {
		this.assignedAgentId = assignedAgentId;
	}

	// Returns ticket creation date and time
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	// Updates ticket creation date and time
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	//Display 
	@Override
	public String toString() {
		return "Ticket ID       : " + ticketId
	            + "\nCustomer ID     : " + customerId
	            + "\nIssue Title     : " + issueTitle
	            + "\nDescription     : " + describtion
	            + "\nPriority        : " + priority
	            + "\nStatus          : " + status
	            + "\nAssigned Agent  : " + assignedAgentId
	            + "\nCreated At      : " + createdAt;
	}

}
