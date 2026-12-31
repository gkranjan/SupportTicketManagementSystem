package com.company.supportTicket.dto;

import java.time.LocalDateTime;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;

public class TicketResponse {

	private int ticketId;
	private int customerId;
	private String issueTitle;
	private String description;
	private Priority priority;
	private TicketStatus status;
	private int assignedAgentId;
	private LocalDateTime createAt;

	/**
	 * Default constructor
	 */
	public TicketResponse() {

	}

	/**
	 * Parameterized constructor
	 * 
	 * @param ticketId
	 * @param customerId
	 * @param issueTitle
	 * @param description
	 * @param priority
	 * @param status
	 * @param assignedAgentId
	 * @param createAt
	 */
	public TicketResponse(int ticketId, int customerId, String issueTitle, String description, Priority priority,
			TicketStatus status, int assignedAgentId, LocalDateTime createAt) {
		super();
		this.ticketId = ticketId;
		this.customerId = customerId;
		this.issueTitle = issueTitle;
		this.description = description;
		this.priority = priority;
		this.status = status;
		this.assignedAgentId = assignedAgentId;
		this.createAt = createAt;
	}

	public int getTicketId() {
		return ticketId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getIssueTitle() {
		return issueTitle;
	}

	public String getDescription() {
		return description;
	}

	public Priority getPriority() {
		return priority;
	}

	public TicketStatus getStatus() {
		return status;
	}

	public int getAssignedAgentId() {
		return assignedAgentId;
	}

	public LocalDateTime getCreateAt() {
		return createAt;
	}

	@Override
	public String toString() {
		return "TicketResponse [ticketId=" + ticketId + ", customerId=" + customerId + ", issueTitle=" + issueTitle
				+ ", description=" + description + ", priority=" + priority + ", status=" + status
				+ ", assignedAgentId=" + assignedAgentId + ", createAt=" + createAt + "]";
	}

}
