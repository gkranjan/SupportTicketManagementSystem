package com.company.supportTicket.exception;

public class InvalidTicketException extends RuntimeException {

	// Constructor with custom error message
	public InvalidTicketException(String message) {
		super(message);
	}

}
