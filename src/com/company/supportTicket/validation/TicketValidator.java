package com.company.supportTicket.validation;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.exception.InvalidTicketException;
import com.company.supportTicket.model.Ticket;

public class TicketValidator {

	/**
	 * 1. Validate ticket before saving
	 */

	public void validateTicket(Ticket ticket) {
		if (ticket == null) {
			throw new InvalidTicketException("Ticket cannot be null");
		}

		validateCustomerId(ticket.getCustomerId());
		validateTitle(ticket.getIssueTitle());
		validateDescription(ticket.getDescribtion());
		validatePriority(ticket.getPriority());
	}

	/**
	 * 2. Validate customer ID
	 */

	public void validateCustomerId(int customerId) {
		if (customerId <= 0) {
			throw new InvalidTicketException("Invalid customer ID");
		}
	}

	/**
	 * 3. Validate ticket title
	 */
	public void validateTitle(String title) {
		if (title == null || title.trim().isEmpty()) {
			throw new InvalidTicketException("Ticket title cannot be empty");
		}
	}

	/**
	 * 4. Validate ticket description
	 * 
	 * @param description
	 */

	public void validateDescription(String description) {
		if (description == null || description.trim().isEmpty()) {

			throw new InvalidTicketException("Ticket description cannot be empty");
		}
	}

	public void validatePriority(Priority priority) {
		if (priority == null) {
			throw new InvalidTicketException("Ticket priority cannot be null");
		}
	}

}
