package com.company.supportTicket.exception;

public class TicketNotFoundException extends RuntimeException {

	// Constructor with custom error message
	public TicketNotFoundException(String message) {
		super(message);
	}

}
